package uk.ac.york.eng1.goosepatrol.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Align;
import uk.ac.york.eng1.goosepatrol.hidden_event.AdventureEvent.Type;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/**
 * A2: Presentation-only feedback for discovered hidden events.
 * Reuses round-owned graphics and does not change gameplay effects.
 */
public final class EventFeedback {

    private static final float WORLD_DURATION=1.8f;
    private static final float NOTICE_DURATION=3f;

    private static final Color POSITIVE=Color.valueOf("A6D58A");
    private static final Color NEGATIVE=Color.valueOf("E98B79");
    private static final Color GOLD=Color.valueOf("E6C66B");
    private static final Color RAIN=Color.valueOf("8BB4D9");
    private static final Color PANEL=Color.valueOf("1B2923");

    public record Notice(Type type,int calmRestored) {
        public String title() {
            return switch(type) {
                case BACKPACK -> "Lost Backpack";
                case ANGRY_GEESE -> "Angry Geese";
                case RELAXATION_BREAK -> "Relaxation Break";
                case RAIN -> "Sudden Rain";
                case SECRET_DUCK -> "Secret Duck";
            };
        }

        public String detail() {
            return switch(type) {
                case BACKPACK -> "+5 Oats / +2 Bread";
                case ANGRY_GEESE -> "Goose speed +30% / 10s";
                case RELAXATION_BREAK -> "+"+calmRestored+" CALM";
                case RAIN -> "Puddles slow movement by 30%";
                case SECRET_DUCK -> "Duck Discoverer / +250 bonus";
            };
        }
    }

    private static final class Burst {
        final Notice notice;
        final float x,y;
        float age;

        Burst(Notice notice,float x,float y) {
            this.notice=notice;
            this.x=x;
            this.y=y;
        }
    }

    private final ArrayDeque<Notice> notices=new ArrayDeque<>();
    private final List<Burst> bursts=new ArrayList<>();
    private float noticeAge;

    public void add(Type type,float x,float y,int calmRestored) {
        Notice notice=new Notice(type,Math.max(0,calmRestored));
        notices.addLast(notice);
        bursts.add(new Burst(notice,x,y));
    }

    public boolean hasNotice() {
        return !notices.isEmpty();
    }

    public Notice currentNotice() {
        return notices.peekFirst();
    }

    public int activeBursts() {
        return bursts.size();
    }

    public void update(float delta) {
        if (!Float.isFinite(delta) || delta<0f)
            throw new IllegalArgumentException("Invalid delta");

        for (Burst burst:bursts) burst.age+=delta;
        bursts.removeIf(b->b.age>=WORLD_DURATION);

        if (notices.isEmpty()) return;

        noticeAge+=delta;
        while (noticeAge>=NOTICE_DURATION && !notices.isEmpty()) {
            notices.removeFirst();
            noticeAge-=NOTICE_DURATION;
        }
        if (notices.isEmpty()) noticeAge=0f;
    }

    private Color color(Type type) {
        return switch(type) {
            case BACKPACK,RELAXATION_BREAK -> POSITIVE;
            case ANGRY_GEESE -> NEGATIVE;
            case RAIN -> RAIN;
            case SECRET_DUCK -> GOLD;
        };
    }

    private void icon(SpriteBatch batch,Texture pixel,
            ItemIcons icons,Type type,float x,float y,float size) {
        batch.setColor(Color.WHITE);

        if (type==Type.BACKPACK || type==Type.SECRET_DUCK) {
            String path=type==Type.BACKPACK
                    ? "textures/events/backpack.png"
                    : "textures/events/duck.png";

            batch.draw(icons.getByPath(path),x,y,size,size);
            return;
        }

        batch.setColor(color(type));
        float u=size/8f;

        String[] pattern=switch(type) {
            case ANGRY_GEESE -> new String[]{
                "11000011","01100110","00111100","00011000",
                "00111100","01100110","11000011","00000000"};
            case RELAXATION_BREAK -> new String[]{
                "00011000","00011000","00011000","11111111",
                "11111111","00011000","00011000","00011000"};
            case RAIN -> new String[]{
                "00111100","01111110","11111111","11111111",
                "00000000","01001010","01001010","10010000"};
            default -> new String[0];
        };

        for(int r=0;r<pattern.length;r++)
            for(int c=0;c<pattern[r].length();c++)
                if(pattern[r].charAt(c)=='1')
                    batch.draw(pixel,x+c*u,y+(7-r)*u,u,u);

        batch.setColor(Color.WHITE);
    }

    public void drawWorld(SpriteBatch batch,Texture pixel,
            BitmapFont font,ItemIcons icons) {
        for(Burst b:bursts) {
            float t=b.age/WORLD_DURATION;
            float radius=14f+t*36f;
            float alpha=1f-t;
            Color c=color(b.notice.type());

            batch.setColor(c.r,c.g,c.b,alpha);

            int count=b.notice.type()==Type.SECRET_DUCK?16:10;

            for(int i=0;i<count;i++) {
                double angle=i*Math.PI*2/count+t;
                batch.draw(pixel,
                        b.x+(float)Math.cos(angle)*radius,
                        b.y+(float)Math.sin(angle)*radius,
                        3f,3f);
            }

            float y=b.y+28f+t*28f;

            icon(batch,pixel,icons,b.notice.type(),
                    b.x-12f,y,24f);

            if (b.notice.type()==Type.BACKPACK) {
                batch.setColor(Color.WHITE);
                batch.draw(icons.getByPath("textures/items/oats.png"),
                        b.x-35f,y+8f,16f,16f);
                batch.draw(icons.getByPath("textures/items/bread.png"),
                        b.x+19f,y+8f,16f,16f);
            }

            if (b.notice.type()==Type.RELAXATION_BREAK) {
                font.setColor(c.r,c.g,c.b,alpha);
                font.draw(batch,b.notice.detail(),
                        b.x-50f,y+40f,100f,Align.center,false);
                font.setColor(Color.WHITE);
            }
        }
        batch.setColor(Color.WHITE);
    }

    public void drawAngry(SpriteBatch batch,Texture pixel,
            Rectangle bounds) {
        float x=bounds.x-7f;
        float y=bounds.y+bounds.height-3f;

        batch.setColor(NEGATIVE);
        batch.draw(pixel,x,y,3f,8f);
        batch.draw(pixel,x,y-5f,3f,3f);
        batch.setColor(Color.WHITE);
    }

    public void drawRain(SpriteBatch batch,Texture pixel,
            float cx,float cy,float width,float height,float time) {
        if(width<=0f || height<=0f) return;

        float left=cx-width/2f;
        float bottom=cy-height/2f;

        batch.setColor(0.52f,0.67f,0.82f,0.08f);
        batch.draw(pixel,left,bottom,width,height);

        batch.setColor(0.68f,0.81f,0.95f,0.48f);

        for(int i=0;i<48;i++) {
            float x=left+((i*0.618034f+time*0.025f)%1f)*width;
            float y=bottom+(1f-((i*0.381966f+time*0.85f)%1f))*height;

            batch.draw(pixel,x,y,1.5f,7f);
            batch.draw(pixel,x+1.5f,y+5f,1.5f,4f);
        }

        batch.setColor(Color.WHITE);
    }

    public void drawNotice(SpriteBatch batch,Texture pixel,
            BitmapFont font,ItemIcons icons,float width,float height) {
        Notice notice=currentNotice();
        if(notice==null) return;

        float w=Math.min(350f,width-32f);
        float x=(width-w)/2f;
        float y=height-126f;

        Color c=color(notice.type());

        batch.setColor(c);
        batch.draw(pixel,x-1f,y-1f,w+2f,54f);

        batch.setColor(PANEL);
        batch.draw(pixel,x,y,w,52f);

        icon(batch,pixel,icons,notice.type(),x+10f,y+10f,32f);

        font.setColor(c);
        font.draw(batch,notice.title(),x+52f,y+43f);

        font.setColor(Color.WHITE);
        font.draw(batch,notice.detail(),x+52f,y+22f);

        batch.setColor(c);
        batch.draw(pixel,x,y,
                w*Math.max(0f,1f-noticeAge/NOTICE_DURATION),2f);

        batch.setColor(Color.WHITE);
    }
}
