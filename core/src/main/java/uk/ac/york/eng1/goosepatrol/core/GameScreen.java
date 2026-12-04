package uk.ac.york.eng1.goosepatrol.core;

import uk.ac.york.eng1.goosepatrol.ui.UiScale;
import java.util.ArrayList;
import java.util.Random;
import uk.ac.york.eng1.goosepatrol.ui.ItemUseEffects;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector3;
import uk.ac.york.eng1.goosepatrol.ui.InventoryView;
import uk.ac.york.eng1.goosepatrol.ui.ItemIcons;
import uk.ac.york.eng1.goosepatrol.pickup.CollectibleManager;
import uk.ac.york.eng1.goosepatrol.item.*;
import com.badlogic.gdx.math.Rectangle;
import uk.ac.york.eng1.goosepatrol.effects.AreaEffects;
import uk.ac.york.eng1.goosepatrol.effects.FeedingZone;
import uk.ac.york.eng1.goosepatrol.effects.EffectType;
import uk.ac.york.eng1.goosepatrol.effects.EffectManager;
import java.util.List;
import uk.ac.york.eng1.goosepatrol.score.RoundStats;
import uk.ac.york.eng1.goosepatrol.score.RoundResult;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.PolygonSprite;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.g2d.PolygonRegion;
import com.badlogic.gdx.graphics.OrthographicCamera;
import uk.ac.york.eng1.goosepatrol.MapManager;
import uk.ac.york.eng1.goosepatrol.HUD;
import uk.ac.york.eng1.goosepatrol.geese.Geese;
import uk.ac.york.eng1.goosepatrol.item.Inventory;
import uk.ac.york.eng1.goosepatrol.item.ItemInput;
import uk.ac.york.eng1.goosepatrol.hidden_event.HiddenEvent;
import uk.ac.york.eng1.goosepatrol.hidden_event.AdventureEvent;
import uk.ac.york.eng1.goosepatrol.geese.GooseWaveManager;
import uk.ac.york.eng1.goosepatrol.mechanics.Player;
import uk.ac.york.eng1.goosepatrol.mechanics.KeyboardInput;
import uk.ac.york.eng1.goosepatrol.item.Item;

/**
 * Gameplay screen. Holds everything belonging to one round
 * (MapManager, geese, Inventory, ItemInput, GameTimer), so restart
 * is just "create a new GameScreen".
 */
public class GameScreen implements Screen {

    private final java.util.Map<Geese,
            uk.ac.york.eng1.goosepatrol.mechanics.GooseAttack>
            gooseAttacks = new java.util.IdentityHashMap<>();

    private final java.util.Map<Geese,
            uk.ac.york.eng1.goosepatrol.mechanics.GooseCharge>
            gooseCharges = new java.util.IdentityHashMap<>();

    private final java.util.Random attackRandom =
            new java.util.Random();



    private float damageNumberTime;
    private int lastDamage;


    private final uk.ac.york.eng1.goosepatrol.mechanics.PlayerVitals vitals =
            new uk.ac.york.eng1.goosepatrol.mechanics.PlayerVitals();

    private final uk.ac.york.eng1.goosepatrol.ui.StatusPanel statusPanel =
            new uk.ac.york.eng1.goosepatrol.ui.StatusPanel();


    private static final int TOTAL_WAVES = 3;
    private final CoreMain game;
    private final GameTimer timer;
    private final MapManager mapManager;
    private final HUD hud;
    private final List<Geese> geese = new ArrayList<>();
    private final List<HiddenEvent> hiddenEvents = new ArrayList<>();
    private final Inventory bag;
    private final ItemIcons itemIcons;
    private final ItemUseEffects itemEffects;
    private final InventoryView inventoryView;
    private final CollectibleManager collectibles =
            new CollectibleManager();
    private float visualTime;

    // A2: Optional tactical radar and attack warnings.
    private final uk.ac.york.eng1.goosepatrol.ui.TacticalOverlay tactical =
            new uk.ac.york.eng1.goosepatrol.ui.TacticalOverlay();

    private boolean radarVisible = true;
    private String eventMessage = "";
    private float eventMessageTime;
    private boolean duckDiscovered;

    private final ItemInput input;
    private final uk.ac.york.eng1.goosepatrol.ui.PauseMenu pauseMenu =
            new uk.ac.york.eng1.goosepatrol.ui.PauseMenu();

    private boolean started;

    private GameState state = GameState.PAUSED; // starts paused
    private final Player player;
    private final Texture playerTexture;
    private final GooseWaveManager waveManager;
    private final Texture gooseTexture;
    private final KeyboardInput keyboard = new KeyboardInput();

    // A2: Each round owns its temporary gameplay effects.
    private final EffectManager effects = new EffectManager();
    private final AreaEffects areas = new AreaEffects(effects);
    private final FeedingZone feedingZone = new FeedingZone();

    private final float basePlayerSpeed =
            keyboard.getControls().getPlayerVelocity();

    /** Creates a new round in the paused state.
     *
     * @param game the game managing screens and shared rendering resources */
    public GameScreen(CoreMain game) {
        this.game = game;
        this.timer = new GameTimer();
        this.mapManager = new MapManager();
        this.playerTexture = new Texture(
            Gdx.files.internal("textures/player/student.png")
        );

        TextureRegion playerFrame = new TextureRegion(
            this.playerTexture, 0, 0, 32, 32
        );

        float[] vertices = {0, 0, 32, 0, 32, 32, 0, 32};
        short[] triangles = {0, 1, 2, 2, 3, 0};

        this.player = new Player(
            new PolygonRegion(playerFrame, vertices, triangles)
        );
        this.player.setPosition(800f, 500f);
        this.mapManager.getCamera().zoom = 0.5f;
        this.hud = new HUD();
        this.bag = new Inventory(this.geese, effects, areas);
        this.itemIcons = new ItemIcons();
        this.itemEffects = new ItemUseEffects(itemIcons);
        this.inventoryView = new InventoryView(bag, itemIcons);
        this.input = new ItemInput(this.bag, this.mapManager.getCamera());
        //goose texture
        gooseTexture = new Texture(Gdx.files.internal("textures/geese/goose.png"));
        waveManager = new GooseWaveManager(geese, game.getBatch(), gooseTexture);
        // Create the first goose wave for this round.
        this.waveManager.NewWave(mapManager.getCollisionManager(), player);
        //Create and register the two hidden events for this round.

        hiddenEvents.add(new AdventureEvent(
                400f, 300f, AdventureEvent.Type.BACKPACK));

        hiddenEvents.add(new AdventureEvent(
                1200f, 800f, AdventureEvent.Type.ANGRY_GEESE));

        hiddenEvents.add(new AdventureEvent(
                250f, 850f, AdventureEvent.Type.FIRST_AID));

        hiddenEvents.add(new AdventureEvent(
                900f, 400f, AdventureEvent.Type.RAIN));

        hiddenEvents.add(new AdventureEvent(
                1350f, 850f, AdventureEvent.Type.SECRET_DUCK));

        List<Rectangle> occupied = new ArrayList<>();
        occupied.add(player.getBoundingRectangle());

        for (Geese goose : geese) {
            occupied.add(goose.getBoundingRectangle());
        }

        collectibles.spawn(
                List.of(
                    new GoldenCorn(3),
                    new Umbrella(2, effects),
                    new TimeWatch(2, effects),
                    new PicnicBasket(2, areas),
                    new MysteryPotion(3, effects, new Random())
                ),
                mapManager.createSpawnPositionFinder(new Random()),
                occupied);



    }

    // --- Screen lifecycle ---

    @Override public void show() { }

    /** Pause input -> if RUNNING: item input, update, end checks -> draw. */
    @Override public void render(float delta) {
        uk.ac.york.eng1.goosepatrol.ui.FullscreenToggle.update();
        if (state == GameState.WON || state == GameState.LOST) {
            return;
        }

        if (state == GameState.PAUSED) {
            switch (pauseMenu.update(game)) {
                case RESUME -> {
                    resumeGame();
                    draw();
                    return;
                }
                case RESTART -> {
                    game.startNewGame();
                    return;
                }
                case DIFFICULTY -> {
                    game.showDifficultyMenu();
                    return;
                }
                case MAIN_MENU -> {
                    game.showMainMenu();
                    return;
                }
                case QUIT -> {
                    Gdx.app.exit();
                    return;
                }
                default -> {}
            }
        } else {
            handlePauseInput();
        }


        if (state == GameState.RUNNING) {
            if (Gdx.input.isKeyJustPressed(Input.Keys.TAB)) {
                radarVisible = !radarVisible;
            }
            float oldX = player.getX();
            float oldY = player.getY();

            boolean moving =
                    Gdx.input.isKeyPressed(Input.Keys.W)
                    || Gdx.input.isKeyPressed(Input.Keys.A)
                    || Gdx.input.isKeyPressed(Input.Keys.S)
                    || Gdx.input.isKeyPressed(Input.Keys.D)
                    || Gdx.input.isKeyPressed(Input.Keys.UP)
                    || Gdx.input.isKeyPressed(Input.Keys.DOWN)
                    || Gdx.input.isKeyPressed(Input.Keys.LEFT)
                    || Gdx.input.isKeyPressed(Input.Keys.RIGHT);

            boolean sprint =
                    Gdx.input.isKeyPressed(Input.Keys.SHIFT_LEFT)
                    || Gdx.input.isKeyPressed(Input.Keys.SHIFT_RIGHT);


            damageNumberTime =
                    Math.max(0f, damageNumberTime - delta);

            // A2: Derive movement speed without accumulating modifiers.
            keyboard.getControls().setPlayerVelocity(
                    basePlayerSpeed * effects.getPlayerSpeedMultiplier()

* (sprint && moving && vitals.canSprint()
        ? uk.ac.york.eng1.goosepatrol.mechanics
                .PlayerVitals.SPRINT_MULTIPLIER
        : 1f));

            keyboard.update(player, bag);


            // A2: Resolve the requested movement before consuming stamina.
            float requestedX = player.getX() - oldX;
            float requestedY = player.getY() - oldY;

            player.setPosition(oldX, oldY);

            var resolved = uk.ac.york.eng1.goosepatrol.mechanics
                    .SafeMovement.resolve(
                        player.getBoundingRectangle(),
                        requestedX, requestedY,
                        bounds -> {
                            var world = mapManager.getWorldBounds();

                            if (world.clampX(bounds.x, bounds.width)
                                    != bounds.x
                                    || world.clampY(bounds.y, bounds.height)
                                    != bounds.y) {
                                return true;
                            }

                            if (mapManager.getCollisionManager()
                                    .collidesWith(bounds)) {
                                return true;
                            }

                            for (Geese goose : geese) {
                                if (!goose.getFlownAway()
                                        && bounds.overlaps(
                                            goose.getBoundingRectangle())) {
                                    return true;
                                }
                            }

                            return false;
                        });

            player.setPosition(resolved.x, resolved.y);

            boolean actuallyMoved =
                    Math.abs(player.getX() - oldX) > 0.001f
                    || Math.abs(player.getY() - oldY) > 0.001f;

            vitals.update(delta, sprint, actuallyMoved, false);

            update(delta);
            effects.update(delta, false);
            areas.removeExpired();
            visualTime += delta;
            eventMessageTime =
                    Math.max(0f, eventMessageTime - delta);
            itemEffects.update(delta);

            boolean inventoryClick =
                    inventoryView.hoveredSlot() >= 0;

            if (inventoryClick &&
                    Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
                inventoryView.handleClick();
            }

            if (!timer.isFinished()) {
                updateWorldCamera();
                input.update(inventoryClick);
                itemEffects.add(input.pollFeedback());
                collectibles.collect(
                        player.getBoundingRectangle(), bag);
            }
            waveManager.removeFlownGeese();

            if (checkEndConditions()) {
                // The end check will switch screens, so stop drawing this one.
                return;
            }
        }

        draw();
        uk.ac.york.eng1.goosepatrol.ui.ScreenshotCapture.update();
    }

    @Override public void resize(int width, int height) {
        if (width > 0 && height > 0) {
            hud.resize(width, height);
        }
    }

    /** Window lost focus: pause the game. */
    @Override public void pause() {
        pauseGame();
    }

    /** Stay paused; player resumes manually. */
    @Override public void resume() {
        // Wait for the player's resume input
    }

    @Override public void hide() { }

    /** Releases the map and HUD resources owned by this screen. */
    @Override public void dispose() {
        pauseMenu.dispose();
        tactical.dispose();
        itemEffects.dispose();
        inventoryView.dispose();
        itemIcons.dispose();
        collectibles.clear();
        effects.clear();
        areas.clear();
        feedingZone.clear();
        mapManager.dispose();
        hud.dispose();
        statusPanel.dispose();
        gooseAttacks.clear();
        gooseCharges.clear();

        if (gooseTexture != null)
        {
            gooseTexture.dispose();
        }
        player.dispose();
        playerTexture.dispose();
    }

    // --- Pause / resume ---

    /** SPACE (start/resume), P and ESC (toggle). */
    private void handlePauseInput() {

        // React once per press so holding a key will not repeatedly toggle pause.
        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE) && state == GameState.PAUSED) {
            resumeGame();
            return;
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.P) || Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            if (state == GameState.RUNNING) {
                pauseGame();
            } else if (state == GameState.PAUSED) {
                resumeGame();
            }
        }
    }

    /** RUNNING -> PAUSED. */
    public void pauseGame() {
        if (state == GameState.RUNNING) {
            state = GameState.PAUSED;
            pauseMenu.reset();
            timer.isPaused = true;
            // Timed effects advance only during gameplay.
        }
    }

    /** PAUSED -> RUNNING. */
    public void resumeGame() {
        if (state == GameState.PAUSED) {
            state = GameState.RUNNING;
            started = true;
            timer.isPaused = false;
            // Timed effects resume with gameplay.
        }
    }

    // --- Update ---

    /** Updates the timer, checks the speed effect and starts waves when needed. */
    private void update(float delta)
    {
        timer.update(delta);
        if (!timer.isFinished()) {
            feedingZone.update(
                    areas.getArea(EffectType.FEEDING_ZONE),
                    delta, false, geese);
        }
        waveManager.removeFlownGeese();
        updateHiddenEvents(this.player);

        if (timer.isFinished()) {
            return;
        }

        // A2: Resolve temporary movement targets independently.
        float playerX = player.getX() + player.getWidth() / 2f;
        float playerY = player.getY() + player.getHeight() / 2f;

        AreaEffects.Area decoy = areas.getArea(EffectType.DECOY);

        gooseAttacks.keySet().retainAll(geese);
        gooseCharges.keySet().retainAll(geese);

        int gooseIndex = 0;

        for (Geese goose : geese) {
            int index = gooseIndex++;
            float gooseX = goose.getBoundingRectangle().x
                    + goose.getBoundingRectangle().width / 2f;
            float gooseY = goose.getBoundingRectangle().y
                    + goose.getBoundingRectangle().height / 2f;

            float targetX = playerX;
            float targetY = playerY;

            if (decoy != null && decoy.contains(gooseX, gooseY)) {
                targetX = decoy.x();
                targetY = decoy.y();
            }

            float dx = gooseX - playerX;
            float dy = gooseY - playerY;

            if (effects.isActive(EffectType.REPEL)
                    && dx * dx + dy * dy <= 120f * 120f) {
                targetX = gooseX + dx;
                targetY = gooseY + dy;
            }


            boolean distracted = decoy != null
                    && decoy.contains(gooseX, gooseY);

            boolean repelled = effects.isActive(EffectType.REPEL)
                    && dx * dx + dy * dy <= 120f * 120f;

            boolean canAttack = goose.isHungry()
                    && !effects.isActive(EffectType.GOOSE_FREEZE)
                    && !repelled && !distracted;

            var attack = gooseAttacks.computeIfAbsent(
                    goose, g -> new uk.ac.york.eng1.goosepatrol
                            .mechanics.GooseAttack(game.getDifficulty()));

            boolean chargeCapable =
                    (waveManager.getWaveCount() == 2 && index == 0)
                    || (waveManager.getWaveCount() >= 3 && index < 2);

            float speed = effects.getGooseSpeedMultiplier()
                    * game.getDifficulty().gooseSpeed;

            var charge = gooseCharges.get(goose);

            if (chargeCapable && charge == null) {
                charge = new uk.ac.york.eng1.goosepatrol
                        .mechanics.GooseCharge(attackRandom, game.getDifficulty());

                gooseCharges.put(goose, charge);
            }

            boolean specialAttack = false;

            if (charge != null) {
                var previous = charge.getState();

                charge.update(delta, canAttack,
                        gooseX, gooseY, playerX, playerY);

                var current = charge.getState();

                if (previous != current && charge.wingsOpen()) {
                    if (current == uk.ac.york.eng1.goosepatrol
                            .mechanics.GooseCharge.State.WARNING) {
                        uk.ac.york.eng1.goosepatrol.audio.GameAudio.playSound("audio/honk.wav", 0.55f);
                    }
                }

                switch (current) {
                    case WARNING, RECOVERY -> {
                        speed = 0f;
                        specialAttack = true;
                    }

                    case CHARGE -> {
                        targetX = gooseX
                                + charge.getDirectionX() * 1000f;
                        targetY = gooseY
                                + charge.getDirectionY() * 1000f;
                        speed *= uk.ac.york.eng1.goosepatrol.mechanics.GooseCharge.SPEED_MULTIPLIER;
                        specialAttack = true;
                    }

                    default -> {}
                }
            }

            goose.GooseMove(
                    player, mapManager.getCollisionManager(),
                    geese, targetX, targetY, speed);

            var gb = goose.getBoundingRectangle();
            var pb = player.getBoundingRectangle();

            boolean inRange =
                    uk.ac.york.eng1.goosepatrol.mechanics.CombatRange.normalHit(gb, pb);

            int oldHealth = vitals.getHealth();

            if (specialAttack) {
                attack.reset();

                if (charge != null) {
                    charge.tryHit(
        uk.ac.york.eng1.goosepatrol.mechanics
            .CombatRange.chargeHit(gb, pb),
        vitals);
                }
            } else {
                boolean wasWarning = attack.isWarning();

                attack.update(delta, inRange, canAttack, vitals);

                if (!wasWarning && attack.isWarning()) {
                    uk.ac.york.eng1.goosepatrol.audio.GameAudio.playSound("audio/honk.wav", 0.35f);
                }
            }

            if (vitals.getHealth() < oldHealth) {
                lastDamage = oldHealth - vitals.getHealth();
                damageNumberTime = 0.8f;
            }
        }

        // Start another wave only after the current one is cleared.
        if (geese.isEmpty() && waveManager.getWaveCount() < TOTAL_WAVES) {
            waveManager.NewWave(mapManager.getCollisionManager(), player);
        }
    }

    /** Checks win then lose; switches screen if the round ended. */
    // A2: Capture gameplay statistics for final scoring.
    private RoundStats createRoundStats(boolean won) {
        int completedWaves = Math.max(
                0, waveManager.getWaveCount()
                - (geese.isEmpty() ? 0 : 1));

        int remainingSeconds = Math.max(
                0, Math.min(300, (int) timer.getRemaining()));

        return new RoundStats(
                won,
                remainingSeconds,
                waveManager.getGeeseSatisfied(),
                completedWaves,
                getTriggeredEventCount(),
                bag.getUsed()
        );
    }

    // A2: Calculate the final result before disposing the game screen.
    private void finishRound(boolean won) {
        int remaining = geese.size();

        // Include geese in waves that have not yet spawned.
        for (int wave = waveManager.getWaveCount() + 1;
                wave <= TOTAL_WAVES; wave++) {
            remaining += 1 + wave;
        }

        RoundResult result = RoundResult.calculate(
                createRoundStats(won),
                hiddenEvents.size(),
                remaining, duckDiscovered);

        game.showEndScreen(result,
                won ? "YOU WIN!"
                : vitals.isDead() ? "OUT OF HEALTH!"
                : "TIME IS UP!");
    }

    private boolean checkEndConditions() {
        if (vitals.isDead()) {
            state = GameState.LOST;
            timer.isPaused = true;
            finishRound(false);
            return true;
        }

        if (hasWon()) {
            state = GameState.WON;
            timer.isPaused = true;

            // Avoid displaying a negative time after the final timer update.
            finishRound(true);

            return true;
        }

        if (timer.isFinished()) {
            state = GameState.LOST;
            timer.isPaused = true;

            finishRound(false);

            return true;
        }

        // It will let render() continue drawing this screen while the round is running.
        return false;
    }

    /** Returns whether all three waves were cleared before time expired. */
    private boolean hasWon() {
        return !timer.isFinished() && waveManager.getWaveCount() >= TOTAL_WAVES && geese.isEmpty();
    }

    /** Triggers each hidden event once when the player enters its range.
     *
     * @param player the player sprite used for position checks
     */

    private void updateHiddenEvents(PolygonSprite player) {
        if (player == null
                || state != GameState.RUNNING
                || timer.isFinished()) {
            return;
        }

        for (HiddenEvent event : hiddenEvents) {
            if (event instanceof AdventureEvent adventure
                    && !event.getIsActivated()
                    && event.isPlayerInActiveRange(player)) {

                if (adventure.trigger(bag, vitals, effects)) {

                    if (adventure.getType()
                            == AdventureEvent.Type.SECRET_DUCK) {
                        duckDiscovered = true;
                    }

                    eventMessage = adventure.getType().getMessage();
                    eventMessageTime = 3f;
                    uk.ac.york.eng1.goosepatrol.audio.GameAudio.playSound("audio/event.wav", 0.65f);
                }
            }
        }
    }

    /** Returns the number of events activated in this round. */
    private int getTriggeredEventCount() {
        int count = 0;

        for (HiddenEvent event : hiddenEvents) {
            if (event.getIsActivated()) {
                count++;
            }
        }

        return count;
    }

    // --- Drawing ---

    /** Map, timer HUD, pause overlay, inventory HUD. */

    /** Synchronise rendering and world-space input coordinates. */
    private void updateWorldCamera() {
        OrthographicCamera camera = mapManager.getCamera();

        float halfWidth = camera.viewportWidth * camera.zoom / 2f;
        float halfHeight = camera.viewportHeight * camera.zoom / 2f;

        float playerCenterX = player.getX() + player.getWidth() / 2f;
        float playerCenterY = player.getY() + player.getHeight() / 2f;

        camera.position.set(
            mapManager.getWorldBounds().cameraX(playerCenterX, halfWidth),
            mapManager.getWorldBounds().cameraY(playerCenterY, halfHeight),
            0f
        );


        camera.update();
    }

    private void draw() {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);

        OrthographicCamera camera = mapManager.getCamera();

        updateWorldCamera();

        mapManager.render();
        if (vitals.getHitFlash() > 0f) {
            player.setColor(Color.RED);
        }

        float renderX = player.getX();
        float renderY = player.getY();

        // Visual-only shake; restore the actual collision position.
        if (vitals.getHitFlash() > 0.1f) {
            float shake = (float) Math.sin(
                    vitals.getHitFlash() * 120f) * 3f;

            player.setPosition(renderX + shake, renderY);
        }

        try {
            player.draw(camera.combined);
        } finally {
            player.setPosition(renderX, renderY);
            player.setColor(Color.WHITE);
        }

        SpriteBatch batch = game.getBatch();

        // Draw geese using the world camera.
        batch.setProjectionMatrix(camera.combined);
        batch.begin();

        for (var pickup : collectibles.getPickups()) {
            float bob = (float) Math.sin(visualTime * 3f) * 4f;

            batch.draw(itemIcons.get(pickup.item()),
                    pickup.x(), pickup.y() + bob, 32f, 32f);
        }

        for (Geese goose : geese) {
            var charge = gooseCharges.get(goose);
            var attack = gooseAttacks.get(goose);

            if (charge != null && charge.getState() ==
                    uk.ac.york.eng1.goosepatrol.mechanics
                        .GooseCharge.State.WARNING) {
                Rectangle bounds = goose.getBoundingRectangle();

                tactical.drawChargeWarning(batch,
                        bounds.x + bounds.width / 2f,
                        bounds.y + bounds.height / 2f,
                        charge.getDirectionX(),
                        charge.getDirectionY(),
                        182f * game.getDifficulty().gooseSpeed);
            }

            boolean warning = (charge != null && charge.wingsOpen())
                    || (attack != null && attack.isWarning());

            if (warning) {
                batch.setColor(1f, 0.72f, 0.65f, 1f);
            }

            if (charge != null && charge.wingsOpen()) {
                goose.drawAttack(
                        charge.getState() ==
                            uk.ac.york.eng1.goosepatrol.mechanics
                                .GooseCharge.State.CHARGE,
                        charge.getDirectionX(),
                        charge.getDirectionY());
            } else {
                goose.draw();
            }

            batch.setColor(Color.WHITE);

            if (warning) {
                game.getFont(16).setColor(Color.RED);
                game.getFont(16).draw(batch, "!",
                        goose.getBoundingRectangle().x + goose.getBoundingRectangle().width / 2f - 3f,
                        goose.getY() + goose.getBoundingRectangle().height + 18f);
                game.getFont(16).setColor(Color.WHITE);
            }
        }

        if (damageNumberTime > 0f) {
            game.getFont(16).setColor(Color.RED);
            game.getFont(16).draw(batch,
                    "-" + lastDamage + " HP",
                    player.getX(),
                    player.getY() + 42f
                            + (0.8f - damageNumberTime) * 25f);
            game.getFont(16).setColor(Color.WHITE);
        }

        // Draw persistent placed items.
        var duckArea = areas.getArea(EffectType.DECOY);

        if (duckArea != null) {
            batch.draw(itemIcons.get(new RubberDuck(0, areas)),
                    duckArea.x() - 16, duckArea.y() - 16, 32, 32);

            itemEffects.drawRing(batch,
                    duckArea.x(), duckArea.y(),
                    duckArea.radius(), Color.YELLOW, 0.45f);
        }

        var basketArea = areas.getArea(EffectType.FEEDING_ZONE);

        if (basketArea != null) {
            batch.draw(itemIcons.get(new PicnicBasket(0, areas)),
                    basketArea.x() - 16, basketArea.y() - 16, 32, 32);

            itemEffects.drawRing(batch,
                    basketArea.x(), basketArea.y(),
                    basketArea.radius(), Color.GREEN, 0.45f);
        }

        // Display the selected item's actual targeting radius.
        if (state == GameState.RUNNING
                && inventoryView.hoveredSlot() < 0) {

            Item selected = bag.getSelected();

            float radius = switch (selected.getName()) {
                case "Oats" -> ((Oats) selected).getTargetRadius();
                case "Bread" -> ((Bread) selected).getTargetRadius();
                case "Golden Corn" -> ((GoldenCorn) selected).getTargetRadius();
                case "Rubber Duck" -> 180f;
                case "Picnic Basket" -> 100f;
                default -> 0f;
            };

            if (radius > 0 && selected.getUses() > 0) {
                Vector3 cursor = camera.unproject(
                        new Vector3(Gdx.input.getX(),
                                Gdx.input.getY(), 0));

                itemEffects.drawRing(batch,
                        cursor.x, cursor.y, radius,
                        Color.WHITE, 0.45f);
            }
        }

        itemEffects.draw(batch);


        batch.end();

        // Switch to screen coordinates for the interface.
        hud.draw(
            batch, timer.getRemaining(), state == GameState.PAUSED,
            bag.getUsed(), getTriggeredEventCount()
        );

        float width = UiScale.width();
        float height = UiScale.height();

        batch.begin();

        statusPanel.drawPlayer(
                batch, game.getFont(16), vitals, height,
                Math.max(0, (int) Math.ceil(timer.getRemaining())),
                bag.getUsed(), getTriggeredEventCount());


        statusPanel.drawCounters(
                batch, game.getFont(16), width, height,
                bag.getUsed(), getTriggeredEventCount());

        statusPanel.drawWaves(
                batch, game.getFont(16), width, height,
                waveManager.getWaveCount(), TOTAL_WAVES, geese.size());

        inventoryView.draw(batch, game.getFont(16));

        if (radarVisible && state == GameState.RUNNING) {
            List<Rectangle> gooseMarkers = new ArrayList<>();
            List<Rectangle> pickupMarkers = new ArrayList<>();

            for (Geese goose : geese) {
                if (!goose.getFlownAway()) {
                    gooseMarkers.add(goose.getBoundingRectangle());
                }
            }

            for (var pickup : collectibles.getPickups()) {
                pickupMarkers.add(new Rectangle(
                        pickup.x(), pickup.y(), 32f, 32f));
            }

            tactical.drawMap(batch, game.getFont(16),
                    20f, 220f, 150f, 120f,
                    mapManager.getWorldBounds().getWidth(),
                    mapManager.getWorldBounds().getHeight(),
                    player.getBoundingRectangle(),
                    gooseMarkers, pickupMarkers);
        }

        itemEffects.drawStatus(
                batch, game.getFont(16), 20f, 168f);


        // A2: Graphical timed-effect indicators.
        float effectY = height - 124f;

        for (var type : EffectType.values()) {
            if (!effects.isActive(type)) continue;

            String label;
            String icon;
            float duration;

            switch (type) {
                case PLAYER_BOOST -> {
                    label = "Speed boost";
                    icon = "energy-drink";
                    duration = 8f;
                }
                case PLAYER_SLOW -> {
                    label = "Slowed";
                    icon = "mystery-potion";
                    duration = 4f;
                }

                case GOOSE_BOOST -> {
                    label = "Angry geese";
                    icon = "energy-drink";
                    duration = 10f;
                }
                case GOOSE_SLOW -> {
                    label = "Goose slow";
                    icon = "frozen-peas";
                    duration = 6f;
                }
                case GOOSE_FREEZE -> {
                    label = "Time freeze";
                    icon = "time-watch";
                    duration = 4f;
                }
                case DECOY -> {
                    label = "Decoy";
                    icon = "rubber-duck";
                    duration = 8f;
                }
                case REPEL -> {
                    label = "Repel";
                    icon = "umbrella";
                    duration = 6f;
                }
                case FEEDING_ZONE -> {
                    label = "Feeding zone";
                    icon = "picnic-basket";
                    duration = 6f;
                }
                default -> {
                    label = type.name();
                    icon = "mystery-potion";
                    duration = 8f;
                }
            }

            statusPanel.drawEffect(
                    batch, game.getFont(16),
                    itemIcons.getByPath(
                        "textures/items/" + icon + ".png"),
                    label,
                    effects.getRemaining(type),
                    duration,
                    width - 194f,
                    effectY);

            effectY -= 49f;
        }





        // A2: Notify the player when a hidden event is discovered.
        if (eventMessageTime > 0f) {
            var font = game.getFont(16);

            font.setColor(1f, 0.88f, 0.45f,
                    Math.min(1f, eventMessageTime * 2f));

            font.draw(batch, eventMessage,
                    0,
                    uk.ac.york.eng1.goosepatrol.ui.UiScale.height() - 65f,
                    uk.ac.york.eng1.goosepatrol.ui.UiScale.width(),
                    com.badlogic.gdx.utils.Align.center,
                    true);

            font.setColor(Color.WHITE);
        }

        if (state == GameState.PAUSED) {
            pauseMenu.draw(game, batch, started);
        }

        batch.end();
    }
}
