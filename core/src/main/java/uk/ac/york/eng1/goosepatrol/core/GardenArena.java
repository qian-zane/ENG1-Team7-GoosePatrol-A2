// A2: Secret garden arena and associated gameplay presentation.
package uk.ac.york.eng1.goosepatrol.core;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;
import uk.ac.york.eng1.goosepatrol.mechanics.PlayerAnimation;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;

import java.util.ArrayList;
import java.util.List;

import uk.ac.york.eng1.goosepatrol.effects.EffectManager;
import uk.ac.york.eng1.goosepatrol.geese.Geese;
import uk.ac.york.eng1.goosepatrol.item.*;
import uk.ac.york.eng1.goosepatrol.mechanics.PlayerVitals;
import uk.ac.york.eng1.goosepatrol.mechanics.SafeMovement;
import uk.ac.york.eng1.goosepatrol.ui.*;

/**
 * Optional isolated garden arena. Uses the same food and goose
 * implementations as the campus but owns independent gameplay state.
 */
public final class GardenArena {

    public enum Outcome { ACTIVE, CLAIMED, ABANDONED, TIME_UP }

    private static final float WIDTH=800f;
    private static final float HEIGHT=520f;

    private final Rectangle boundary=new Rectangle(20,20,760,480);
    private Rectangle player=new Rectangle(384,60,32,32);

    private final CoreMain game;
    private final SecretGardenChallenge challenge;
    private final Texture playerTexture,pixel;
    private final OrthographicCamera camera=new OrthographicCamera();
    private final OrthographicCamera hudCamera=new OrthographicCamera();

    private final List<Geese> geese=new ArrayList<>();
    private final EffectManager effects=new EffectManager();
    private final PlayerVitals vitals=new PlayerVitals();

    private final Inventory inventory;
    private final InventoryView inventoryView;
    private final ItemInput input;
    private final ItemUseEffects itemEffects;

    private boolean paused;
    private final TacticalOverlay tactical=new TacticalOverlay();
    private final PlayerAnimation animation=new PlayerAnimation();
    private final Vector3 cursor=new Vector3();

    private static final float HUD_TOP=112f;
    private static final float HUD_BOTTOM=100f;

    private static final Rectangle CHEST=
            new Rectangle(380,420,40,32);

    public GardenArena(CoreMain game,
            SecretGardenChallenge challenge,
            Texture playerTexture,Texture gooseTexture,
            Texture pixel,ItemIcons icons) {
        this.game=game;
        this.challenge=challenge;
        this.playerTexture=playerTexture;
        this.pixel=pixel;

        for(int i=0;i<challenge.stock().geese();i++) {
            Geese goose=new Geese();
            float x=116f+(i%5)*132f;
            float y=320f+(i/5)*100f;

            goose.placeArenaSpawn(x,y,boundary);
            goose.setBatch(game.getBatch());
            goose.setTexture(gooseTexture);
            geese.add(goose);
        }

        if(!challenge.enter(geese,effects))
            throw new IllegalStateException("Challenge unavailable");

        inventory=challenge.inventory();
        inventoryView=new InventoryView(inventory,icons);
        input=new ItemInput(inventory,camera);
        itemEffects=new ItemUseEffects(icons);
    }

    public void pause() {
        paused=true;
    }

    private boolean key(int code) {
        return Gdx.input.isKeyPressed(code);
    }

    public Outcome render(float delta,GameTimer timer) {
        FullscreenToggle.update();

        if(Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE))
            return Outcome.ABANDONED;

        if(Gdx.input.isKeyJustPressed(Input.Keys.P))
            paused=!paused;

        if(Gdx.input.isKeyJustPressed(Input.Keys.SPACE))
            paused=false;

        if(!paused) {
            timer.update(delta);

            if(timer.isFinished()) return Outcome.TIME_UP;

            update(delta);

            if(vitals.isOverwhelmed())
                return Outcome.ABANDONED;

            challenge.checkCleared();

            if(challenge.state()==SecretGardenChallenge.State.CLEARED
                    && nearChest()
                    && Gdx.input.isKeyJustPressed(Input.Keys.F))
                return Outcome.CLAIMED;
        }

        draw(timer);
        ScreenshotCapture.update();

        return Outcome.ACTIVE;
    }

    private void configureCamera() {
        float aspect=(float)Math.max(1,Gdx.graphics.getWidth())
                /Math.max(1,Gdx.graphics.getHeight());

        float uiHeight=UiScale.height();
        float available=Math.max(0.35f,
                1f-(HUD_TOP+HUD_BOTTOM)/uiHeight);

        float height=Math.max(
                (HEIGHT+24f)/available,(WIDTH+40f)/aspect);

        camera.setToOrtho(false,height*aspect,height);
        camera.position.set(WIDTH/2f,
                HEIGHT/2f+(HUD_TOP-HUD_BOTTOM)
                    *height/(2f*uiHeight),0);
        camera.update();
    }

    private void update(float delta) {
        configureCamera();

        float dx=(key(Input.Keys.D)?1f:0f)
                -(key(Input.Keys.A)?1f:0f);
        float dy=(key(Input.Keys.W)?1f:0f)
                -(key(Input.Keys.S)?1f:0f);

        float length=(float)Math.hypot(dx,dy);
        boolean moving=length>0f;

        vitals.update(delta,key(Input.Keys.SHIFT_LEFT)
                ||key(Input.Keys.SHIFT_RIGHT),moving,false);

        float oldX=player.x;
        float oldY=player.y;

        if(moving) {
            float speed=150f*vitals.getSpeedMultiplier();

            player=SafeMovement.resolve(player,
                    dx/length*speed*delta,
                    dy/length*speed*delta,
                    bounds->!boundary.contains(bounds)
                        || geese.stream().anyMatch(g->
                            g.isHungry()
                            && bounds.overlaps(g.getBoundingRectangle())));
        }

        animation.update(delta,
                player.x-oldX,player.y-oldY,vitals.isSprinting());

        effects.update(delta,false);
        itemEffects.update(delta);

        boolean inventoryClick=inventoryView.hoveredSlot()>=0;

        if(inventoryClick
                && Gdx.input.isButtonJustPressed(Input.Buttons.LEFT))
            inventoryView.handleClick();

        input.updateSelection();

        if(challenge.state()==SecretGardenChallenge.State.ACTIVE) {
            input.useSelected(
                    inventoryClick || !isWorldPointer(),
                    player.x+16f,player.y+16f);

            itemEffects.add(input.pollFeedback());

            for(Geese goose:geese) {
                if(!goose.isHungry()) continue;

                goose.moveInArena(boundary,player,geese,delta,
                        effects.getGooseSpeedMultiplier()
                            *game.getDifficulty().gooseSpeed);

                float distance=(float)Math.hypot(
                        goose.getTargetX()-player.x-16f,
                        goose.getTargetY()-player.y-16f);

                if(distance<65f
                        && !effects.isActive(
                            uk.ac.york.eng1.goosepatrol.effects
                                .EffectType.GOOSE_FREEZE)) {
                    vitals.applyPressure(
                            game.getDifficulty().approachPressure);
                }
            }
        }
    }

    private boolean isWorldPointer() {
        float mouseY=UiScale.mouseY();

        if(mouseY<HUD_BOTTOM
                || mouseY>UiScale.height()-HUD_TOP)
            return false;

        camera.unproject(cursor.set(
                Gdx.input.getX(),Gdx.input.getY(),0f));

        return boundary.contains(cursor.x,cursor.y);
    }

    private void drawTargetPreview(SpriteBatch batch) {
        if(paused
                || challenge.state()!=SecretGardenChallenge.State.ACTIVE
                || inventoryView.hoveredSlot()>=0
                || !isWorldPointer())
            return;

        Item selected=inventory.getSelected();
        float radius=GameplayBalance.targetRadius(selected);

        if(radius<=0f || selected.getUses()<=0) return;

        float px=player.x+player.width/2f;
        float py=player.y+player.height/2f;

        boolean inRange=GameplayBalance.withinCastRange(
                px,py,cursor.x,cursor.y);

        boolean food=selected instanceof Oats
                || selected instanceof Bread
                || selected instanceof GoldenCorn;

        var targets=inRange
                ? FeedingTargets.select(
                    selected,cursor.x,cursor.y,geese)
                : List.<Feedable>of();

        tactical.drawTargeting(
                batch,game.getFont(16),
                px,py,cursor.x,cursor.y,
                GameplayBalance.CAST_RANGE,
                radius,inRange,
                !food || !targets.isEmpty());

        for(var target:targets) {
            if(!(target instanceof Geese goose)) continue;

            Rectangle bounds=goose.getBoundingRectangle();

            itemEffects.drawRing(batch,
                    bounds.x+bounds.width/2f,
                    bounds.y+bounds.height/2f,
                    Math.max(bounds.width,bounds.height)/2f+5f,
                    Color.valueOf("B6DC87"),0.65f);

            int predicted=Math.min(goose.getRequiredFeeds(),
                    goose.getCompletedFeeds()
                    +(selected instanceof GoldenCorn?3:1));

            drawFeedProgress(batch,goose,predicted);
        }
    }

    private void drawFeedProgress(SpriteBatch batch,
            Geese goose,int predicted) {

        Rectangle b=goose.getBoundingRectangle();
        int completed=goose.getCompletedFeeds();
        int required=goose.getRequiredFeeds();

        float width=Math.max(30f,b.width);
        float x=b.x+(b.width-width)/2f;
        float y=b.y+b.height+8f;
        float segment=width/required;

        rect(batch,"293B2D",x-1,y-1,width+2,7);

        for(int i=0;i<required;i++) {
            String color=i<completed?"A4D175"
                    :i<predicted?"E4CB78":"52624B";

            rect(batch,color,x+i*segment,y,segment-1,5);
        }
    }

    private boolean nearChest() {
        return Math.hypot(player.x+16f-CHEST.x-20f,
                player.y+16f-CHEST.y-16f)<64f;
    }

    private void rect(SpriteBatch batch,String color,
            float x,float y,float w,float h) {
        batch.setColor(Color.valueOf(color));
        batch.draw(pixel,x,y,w,h);
        batch.setColor(Color.WHITE);
    }

    /** Decorative terrain only: all interior ground remains walkable. */
    private void drawGardenGround(SpriteBatch batch) {
        rect(batch,"263D32",0,0,WIDTH,HEIGHT);
        rect(batch,"6D9258",20,20,760,480);

        // Irregular grass patches rather than diagonal patterns.
        for(int i=0;i<120;i++) {
            int hash=(i+1)*1103515245+12345;
            float x=28+Math.floorMod(hash,730);
            float y=28+Math.floorMod(hash^(hash>>>16),455);

            rect(batch,i%3==0?"789D62":"63874F",
                    x,y,4+i%3*3,4);
        }

        // Central stone walkway and cross-path.
        rect(batch,"9A9675",350,20,100,480);
        rect(batch,"BDB18A",356,20,88,480);

        rect(batch,"9A9675",20,238,760,60);
        rect(batch,"BDB18A",20,244,760,48);

        for(int y=24;y<496;y+=24) {
            for(int x=360;x<440;x+=28) {
                rect(batch,"C9BD96",x,y,25,21);
                rect(batch,"AFA27E",x,y,25,2);
            }
        }

        for(int x=24;x<776;x+=28) {
            rect(batch,"C9BD96",x,248,25,40);
            rect(batch,"AFA27E",x,248,25,2);
        }

        // Treasure courtyard.
        rect(batch,"9A9675",326,390,148,94);
        rect(batch,"D0C39C",332,396,136,82);

        for(int x=336;x<464;x+=24)
            for(int y=400;y<474;y+=24)
                rect(batch,"C2B58E",x,y,21,21);

        // Layered stone boundary.
        for(int x=0;x<800;x+=32) {
            rect(batch,"354A3D",x,0,30,18);
            rect(batch,"6D7865",x+2,5,26,10);
            rect(batch,"354A3D",x,502,30,18);
            rect(batch,"6D7865",x+2,507,26,10);
        }

        for(int y=20;y<500;y+=32) {
            rect(batch,"354A3D",0,y,18,30);
            rect(batch,"6D7865",4,y+2,10,26);
            rect(batch,"354A3D",782,y,18,30);
            rect(batch,"6D7865",786,y+2,10,26);
        }

        // Decorative flower beds along the edges.
        for(int i=0;i<14;i++) {
            float x=42+i*54;

            if(x>320 && x<480) continue;

            flower(batch,x,40,i);
            flower(batch,x,478,i+1);
        }

        for(int i=0;i<7;i++) {
            flower(batch,42,84+i*60,i);
            flower(batch,752,84+i*60,i+1);
        }
    }

    private void flower(SpriteBatch batch,float x,float y,int type) {
        rect(batch,"527548",x-7,y-4,18,12);
        rect(batch,"3E623C",x-2,y-3,4,12);
        rect(batch,"8EB16C",x-6,y,6,4);

        String petal=type%3==0?"E5B6CF"
                :type%3==1?"E7D58B":"C2B1E6";

        rect(batch,petal,x-5,y+6,10,6);
        rect(batch,petal,x-3,y+4,6,10);
        rect(batch,"F2D780",x-1,y+7,3,4);
    }

    private void statusBar(SpriteBatch batch,
            String label,float value,float x,float y,
            float width,String color) {

        game.getFont(16).draw(batch,
                label+" "+Math.round(value)+"/100",x,y+23);

        rect(batch,"0E1A15",x,y,width,9);

        rect(batch,color,x+1,y+1,
                (width-2)*Math.max(0f,Math.min(1f,value/100f)),7);
    }

    private void draw(GameTimer timer) {
        configureCamera();
        ScreenUtils.clear(0.08f,0.13f,0.10f,1f);

        SpriteBatch batch=game.getBatch();
        batch.setProjectionMatrix(camera.combined);
        batch.begin();

        drawGardenGround(batch);

        for(Geese goose:geese) {
            if(!goose.isHungry()) continue;
            goose.draw();

            drawFeedProgress(batch,goose,
                    goose.getCompletedFeeds());
        }

        int frame=animation.frame()==1
                && playerTexture.getWidth()>=64?32:0;

        batch.draw(playerTexture,
                player.x-6f,player.y,44f,44f,
                frame,0,32,32,animation.facingLeft(),false);

        drawTargetPreview(batch);

        if(challenge.state()==SecretGardenChallenge.State.CLEARED) {
            rect(batch,"60462D",CHEST.x,CHEST.y,40,32);
            rect(batch,"AE8140",CHEST.x+3,CHEST.y+4,34,24);
            rect(batch,"E6C56D",CHEST.x+16,CHEST.y+7,8,12);

            game.getFont(16).setColor(Color.GOLD);
            game.getFont(16).draw(batch,
                    nearChest()?"F - Claim treasure":"Treasure unlocked",
                    CHEST.x-100,CHEST.y+56,240,Align.center,false);
            game.getFont(16).setColor(Color.WHITE);
        }

        itemEffects.draw(batch);
        batch.end();

        float w=UiScale.width();
        float h=UiScale.height();

        hudCamera.setToOrtho(false,w,h);
        batch.setProjectionMatrix(hudCamera.combined);
        batch.begin();

        rect(batch,"1B2923",0,h-HUD_TOP,w,HUD_TOP);

        game.getFont(24).setColor(Color.GOLD);
        game.getFont(24).draw(batch,"SECRET GOOSE GARDEN",
                0,h-10,w,Align.center,false);
        game.getFont(24).setColor(Color.WHITE);

        String status="Geese remaining: "+challenge.remainingGeese()
                +"/"+challenge.stock().geese()
                +"   "+timer.format();

        game.getFont(16).draw(batch,status,
                0,h-42,w,Align.center,false);

        String objective=challenge.state()
                ==SecretGardenChallenge.State.CLEARED
                ?"Treasure unlocked! Approach chest and press F"
                :"Feed all geese | Temporary inventory | ESC: Leave";

        game.getFont(16).draw(batch,objective,
                0,h-60,w,Align.center,false);

        float barWidth=Math.min(180f,w*0.38f);

        statusBar(batch,"CALM",vitals.getComposure(),
                w/2f-barWidth-12f,h-104f,
                barWidth,"91BF78");

        statusBar(batch,"STAMINA",vitals.getStamina(),
                w/2f+12f,h-104f,
                barWidth,"78B8D4");

        inventoryView.draw(batch,game.getFont(16));

        if(paused) {
            rect(batch,"1B2923",w/2f-150,h/2f-45,300,90);
            game.getFont(24).draw(batch,"PAUSED",
                    w/2f-150,h/2f+28,300,Align.center,false);
            game.getFont(16).draw(batch,"SPACE to resume",
                    w/2f-150,h/2f-10,300,Align.center,false);
        }

        batch.end();
    }

    public void dispose() {
        inventoryView.dispose();
        itemEffects.dispose();
        tactical.dispose();
        effects.clear();
    }
}
