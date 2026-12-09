package uk.ac.york.eng1.goosepatrol.core;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.PolygonRegion;
import com.badlogic.gdx.graphics.g2d.PolygonSprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import uk.ac.york.eng1.goosepatrol.HUD;
import uk.ac.york.eng1.goosepatrol.MapManager;
import uk.ac.york.eng1.goosepatrol.effects.AreaEffects;
import uk.ac.york.eng1.goosepatrol.effects.EffectManager;
import uk.ac.york.eng1.goosepatrol.effects.EffectType;
import uk.ac.york.eng1.goosepatrol.effects.FeedingZone;
import uk.ac.york.eng1.goosepatrol.geese.Geese;
import uk.ac.york.eng1.goosepatrol.geese.GooseWaveManager;
import uk.ac.york.eng1.goosepatrol.hidden_event.AdventureEvent;
import uk.ac.york.eng1.goosepatrol.hidden_event.HiddenEvent;
import uk.ac.york.eng1.goosepatrol.item.Bread;
import uk.ac.york.eng1.goosepatrol.item.GoldenCorn;
import uk.ac.york.eng1.goosepatrol.item.Inventory;
import uk.ac.york.eng1.goosepatrol.item.Item;
import uk.ac.york.eng1.goosepatrol.item.ItemInput;
import uk.ac.york.eng1.goosepatrol.item.MysteryPotion;
import uk.ac.york.eng1.goosepatrol.item.Oats;
import uk.ac.york.eng1.goosepatrol.item.PicnicBasket;
import uk.ac.york.eng1.goosepatrol.item.RubberDuck;
import uk.ac.york.eng1.goosepatrol.item.TimeWatch;
import uk.ac.york.eng1.goosepatrol.item.Umbrella;
import uk.ac.york.eng1.goosepatrol.mechanics.KeyboardInput;
import uk.ac.york.eng1.goosepatrol.mechanics.Player;
import uk.ac.york.eng1.goosepatrol.pickup.CollectibleManager;
import uk.ac.york.eng1.goosepatrol.score.RoundResult;
import uk.ac.york.eng1.goosepatrol.score.RoundStats;
import uk.ac.york.eng1.goosepatrol.ui.InventoryView;
import uk.ac.york.eng1.goosepatrol.ui.ItemIcons;
import uk.ac.york.eng1.goosepatrol.ui.ItemUseEffects;
import uk.ac.york.eng1.goosepatrol.ui.UiScale;

/**
 * Gameplay screen. Holds everything belonging to one round
 * (MapManager, geese, Inventory, ItemInput, GameTimer), so restart
 * is just "create a new GameScreen".
 */
public class GameScreen implements Screen {

    private final java.util.Map<Geese,
            uk.ac.york.eng1.goosepatrol.mechanics.GoosePressure>
            goosePressureStates = new java.util.IdentityHashMap<>();

    private final java.util.Map<Geese,
            uk.ac.york.eng1.goosepatrol.mechanics.GooseCharge>
            gooseCharges = new java.util.IdentityHashMap<>();

    private final java.util.Random rushRandom =
            new java.util.Random();



    private float pressureNumberTime;
    private int lastPressure;


    private final uk.ac.york.eng1.goosepatrol.mechanics.PlayerVitals vitals =
            new uk.ac.york.eng1.goosepatrol.mechanics.PlayerVitals();

    private final uk.ac.york.eng1.goosepatrol.ui.StatusPanel statusPanel =
            new uk.ac.york.eng1.goosepatrol.ui.StatusPanel();


    private final int totalWaves;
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

    // A2: Optional tactical radar and approach warnings.
    private final uk.ac.york.eng1.goosepatrol.ui.TacticalOverlay tactical =
            new uk.ac.york.eng1.goosepatrol.ui.TacticalOverlay();

    private boolean radarVisible = true;
    private boolean performanceVisible;
    private float performanceElapsed;
    private int performanceFrames;
    private float worstFrameMs;
    private float displayedWorstMs;
    private int displayedFps;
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
    private final boolean tutorialMode;
    private Texture tutorialPanelTexture;
    private Texture progressPixel;

    private final SupplyStation supply = new SupplyStation();
    private Rectangle supplyBounds;
    private Texture supplyPixel;

    private final TutorialProgress tutorial = new TutorialProgress();

    public GameScreen(CoreMain game) {
        this(game, false);
    }

    public GameScreen(CoreMain game, boolean tutorialMode) {
        this.tutorialMode = tutorialMode;
        var progressPixmap = new com.badlogic.gdx.graphics.Pixmap(
                1,1,com.badlogic.gdx.graphics.Pixmap.Format.RGBA8888);
        progressPixmap.setColor(Color.WHITE);
        progressPixmap.fill();
        progressPixel = new Texture(progressPixmap);
        progressPixmap.dispose();

        if (tutorialMode) {
            var pixel = new com.badlogic.gdx.graphics.Pixmap(
                    1, 1,
                    com.badlogic.gdx.graphics.Pixmap.Format.RGBA8888);
            pixel.setColor(Color.WHITE);
            pixel.fill();
            tutorialPanelTexture = new Texture(pixel);
            pixel.dispose();
        }

        this.game = game;
        this.totalWaves = game.getDifficulty().totalWaves();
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
        this.bag = new Inventory(this.geese, effects, areas, game.getDifficulty());
        this.itemIcons = new ItemIcons();
        this.itemEffects = new ItemUseEffects(itemIcons);
        this.inventoryView = new InventoryView(bag, itemIcons);
        this.input = new ItemInput(this.bag, this.mapManager.getCamera());
        //goose texture
        gooseTexture = new Texture(Gdx.files.internal("textures/geese/goose.png"));
        waveManager = new GooseWaveManager(geese, game.getBatch(), gooseTexture);
        if (tutorialMode) {
            waveManager.configureWaveSize(wave -> 1);
        } else {
            waveManager.configureWaveSize(game.getDifficulty()::geeseInWave);
            waveManager.configureBoss(totalWaves, game.getDifficulty().bossFeeds);
        }
        // Create the first goose wave for this round.
        this.waveManager.NewWave(mapManager.getCollisionManager(), player);
        if (tutorialMode && !geese.isEmpty()) {
            geese.get(0).placeTrainingSpawn(
                    mapManager.getCollisionManager(), player);
            radarVisible = false;
        }
        // A2: Register five distinct hidden events for this round.

        hiddenEvents.add(new AdventureEvent(
                400f, 300f, AdventureEvent.Type.BACKPACK));

        hiddenEvents.add(new AdventureEvent(
                1200f, 800f, AdventureEvent.Type.ANGRY_GEESE));

        hiddenEvents.add(new AdventureEvent(
                250f, 850f, AdventureEvent.Type.RELAXATION_BREAK));

        hiddenEvents.add(new AdventureEvent(
                900f, 400f, AdventureEvent.Type.RAIN));

        hiddenEvents.add(new AdventureEvent(
                1350f, 850f, AdventureEvent.Type.SECRET_DUCK));

        List<Rectangle> occupied = new ArrayList<>();
        occupied.add(player.getBoundingRectangle());

        for (Geese goose : geese) {
            occupied.add(goose.getBoundingRectangle());
        }

        if (!tutorialMode) {
            supplyBounds = findSupplyPosition();

            if (supplyBounds != null) {
                occupied.add(new Rectangle(supplyBounds));
                var pixel = new com.badlogic.gdx.graphics.Pixmap(
                        1, 1,
                        com.badlogic.gdx.graphics.Pixmap.Format.RGBA8888);
                pixel.setColor(Color.WHITE);
                pixel.fill();
                supplyPixel = new Texture(pixel);
                pixel.dispose();
            }
        }

        if (!tutorialMode) collectibles.spawn(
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

        if (Gdx.input.isKeyJustPressed(Input.Keys.F3)) {
            performanceVisible = !performanceVisible;
            performanceElapsed = 0f;
            performanceFrames = 0;
            worstFrameMs = 0f;
        }

        if (performanceVisible && state == GameState.RUNNING) {
            performanceElapsed += delta;
            performanceFrames++;
            worstFrameMs = Math.max(worstFrameMs,delta*1000f);
            if (performanceElapsed >= 1f) {
                displayedFps = Math.round(
                        performanceFrames/performanceElapsed);
                displayedWorstMs = worstFrameMs;
                performanceElapsed = 0f;
                performanceFrames = 0;
                worstFrameMs = 0f;
            }
        }
        if (state == GameState.WON || state == GameState.LOST) {
            return;
        }

        if (tutorialMode) {
            if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
                game.showDifficultyMenu();
                return;
            }
            if (tutorial.getStep() == TutorialProgress.Step.COMPLETE) {
                if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
                    game.showDifficultyMenu();
                    return;
                }
                draw();
                return;
            }
            if (state == GameState.PAUSED) resumeGame();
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
            if (!tutorialMode) handlePauseInput();
        }


        if (state == GameState.RUNNING) {
            if (Gdx.input.isKeyJustPressed(Input.Keys.TAB)) {
                radarVisible = !radarVisible;
            }
            var trainingStep = tutorial.getStep();
            boolean collectedTrainingItem = false;
            boolean completedTrainingSupply = false;
            int previousSlot = bag.getSelectedIndex();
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


            pressureNumberTime =
                    Math.max(0f, pressureNumberTime - delta);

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

            player.updateAnimation(delta,
                    player.getX() - oldX,
                    player.getY() - oldY,
                    vitals.isSprinting());

            int calmBeforeUpdate = vitals.getComposure();

            if (!tutorialMode) {
                update(delta);
                updateSupply(delta, actuallyMoved,
                        vitals.getComposure() < calmBeforeUpdate);
            }
            if (tutorialMode
                    && trainingStep == TutorialProgress.Step.RESUPPLY) {
                completedTrainingSupply =
                        updateSupply(delta, actuallyMoved, false);
            }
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

            if (tutorialMode
                    && tutorial.getStep() == TutorialProgress.Step.FEED) {
                for (Item item : bag.getItems()) {
                    if (item instanceof Oats && item.getUses() == 0) {
                        item.addUses(5);
                    }
                }
            }

            if (!timer.isFinished()) {
                updateWorldCamera();
                input.updateSelection();
                boolean blockTrainingUse = tutorialMode
                        && (!tutorial.allowsFeeding()
                            || !(bag.getSelected() instanceof Oats));

                if (blockTrainingUse && !inventoryClick
                        && Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
                    eventMessage = "Complete the current step first.";
                    eventMessageTime = 2f;
                }

                input.useSelected(inventoryClick || blockTrainingUse,
                        player.getX() + player.getWidth() / 2f,
                        player.getY() + player.getHeight() / 2f);
                itemEffects.add(input.pollFeedback());
                if (!tutorialMode
                        || trainingStep == TutorialProgress.Step.COLLECT) {
                    var collected = collectibles.collect(
                            player.getBoundingRectangle(), bag);
                    collectedTrainingItem = !collected.isEmpty();
                }
            }
            waveManager.removeFlownGeese();

            if (tutorialMode) {
                tutorial.observe(
                        (float)Math.hypot(player.getX()-oldX,
                                          player.getY()-oldY),
                        (bag.getSelectedIndex() != previousSlot
                            && bag.getSelected() instanceof Oats)
                        || (bag.getSelected() instanceof Oats
                            && (Gdx.input.isKeyJustPressed(Input.Keys.NUM_1)
                                || (inventoryClick
                                    && Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)))),
                        waveManager.getGeeseSatisfied() > 0,
                        vitals.isSprinting() && actuallyMoved,
                        collectedTrainingItem,
                        completedTrainingSupply);

                if (trainingStep == TutorialProgress.Step.SWITCH
                        && previousSlot != bag.getSelectedIndex()) {
                    boolean q = Gdx.input.isKeyJustPressed(Input.Keys.Q);
                    boolean e = Gdx.input.isKeyJustPressed(Input.Keys.E);
                    tutorial.observeSwitch(q && !e, e && !q);
                }

                if (trainingStep != tutorial.getStep()) {
                    eventMessage = "Step completed!";
                    eventMessageTime = 2f;

                    switch (tutorial.getStep()) {
                        case SWITCH, SELECT -> bag.select(1);
                        case FEED -> {
                            bag.select(0);
                            if (!geese.isEmpty()) {
                                geese.get(0).placeTrainingSpawn(
                                    mapManager.getCollisionManager(), player);
                            }
                        }
                        case COLLECT -> prepareTrainingPickup();
                        case RESUPPLY -> prepareTrainingSupply();
                        default -> {}
                    }
                }
            }

            if (!tutorialMode && checkEndConditions()) {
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

            // Preserve world proportions when resizing or toggling fullscreen.
            OrthographicCamera camera = mapManager.getCamera();
            camera.viewportWidth =
                    camera.viewportHeight * ((float) width / height);

            updateWorldCamera();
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
        if (tutorialPanelTexture != null) {
            tutorialPanelTexture.dispose();
            tutorialPanelTexture = null;
        }

        if (progressPixel != null) progressPixel.dispose();
        if (supplyPixel != null) supplyPixel.dispose();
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
        goosePressureStates.clear();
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
            supply.cancel();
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

        goosePressureStates.keySet().retainAll(geese);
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

            boolean canApplyPressure = goose.isHungry()
                    && !effects.isActive(EffectType.GOOSE_FREEZE)
                    && !repelled && !distracted;

            var approach = goosePressureStates.computeIfAbsent(
                    goose, g -> new uk.ac.york.eng1.goosepatrol
                            .mechanics.GoosePressure(game.getDifficulty()));

            approach.setBoss(goose.isBoss());

            boolean chargeCapable = goose.isBoss() ||
                    (waveManager.getWaveCount() == 2 && index == 0)
                    || (waveManager.getWaveCount() >= 3 && index < 2);

            float speed = effects.getGooseSpeedMultiplier(dx, dy)
                    * game.getDifficulty().gooseSpeed;

            var charge = gooseCharges.get(goose);

            if (chargeCapable && charge == null) {
                charge = new uk.ac.york.eng1.goosepatrol
                        .mechanics.GooseCharge(rushRandom, game.getDifficulty());

                charge.setBoss(goose.isBoss());
                gooseCharges.put(goose, charge);
            }

            boolean specialApproach = false;

            if (charge != null) {
                var previous = charge.getState();

                charge.update(delta, canApplyPressure,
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
                        specialApproach = true;
                    }

                    case CHARGE -> {
                        targetX = gooseX
                                + charge.getDirectionX() * 1000f;
                        targetY = gooseY
                                + charge.getDirectionY() * 1000f;
                        speed *= uk.ac.york.eng1.goosepatrol.mechanics.GooseCharge.SPEED_MULTIPLIER;
                        specialApproach = true;
                    }

                    default -> {}
                }
            }

            goose.GooseMove(
                    player, mapManager.getCollisionManager(),
                    geese, targetX, targetY, speed,
                    !specialApproach && !repelled);

            var gb = goose.getBoundingRectangle();
            var pb = player.getBoundingRectangle();

            boolean inRange =
                    uk.ac.york.eng1.goosepatrol.mechanics.PressureRange.normalPressureRange(gb, pb);

            int oldComposure = vitals.getComposure();

            if (specialApproach) {
                approach.reset();

                if (charge != null) {
                    charge.tryApplyPressure(
        uk.ac.york.eng1.goosepatrol.mechanics
            .PressureRange.rushPressureRange(gb, pb),
        vitals);
                }
            } else {
                boolean wasWarning = approach.isWarning();

                approach.update(delta, inRange, canApplyPressure, vitals);

                if (!wasWarning && approach.isWarning()) {
                    uk.ac.york.eng1.goosepatrol.audio.GameAudio.playSound("audio/honk.wav", 0.35f);
                }
            }

            if (vitals.getComposure() < oldComposure) {
                int received = oldComposure - vitals.getComposure();
                lastPressure = pressureNumberTime > 0f
                        ? lastPressure + received : received;
                pressureNumberTime = 0.8f;
            }
        }

        // Start another wave only after the current one is cleared.
        if (geese.isEmpty() && waveManager.getWaveCount() < totalWaves) {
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
                wave <= totalWaves; wave++) {
            remaining += game.getDifficulty().geeseInWave(wave);
        }

        RoundResult result = RoundResult.calculate(
                createRoundStats(won),
                hiddenEvents.size(),
                remaining, duckDiscovered);

        result = new RoundResult(
                result.stats(), result.achievements(),
                result.score(), timer.getElapsedSeconds());

        game.showEndScreen(result,
                won ? "YOU WIN!"
                : vitals.isOverwhelmed() ? "OUT OF COMPOSURE!"
                : "TIME IS UP!");
    }

    private boolean checkEndConditions() {
        RoundOutcome outcome = RoundOutcome.evaluate(
                vitals.isOverwhelmed(),
                timer.isFinished(),
                waveManager.getWaveCount(),
                totalWaves,
                geese.size());

        if (!outcome.isFinished()) {
            return false;
        }

        boolean won = outcome.isVictory();
        state = won ? GameState.WON : GameState.LOST;
        timer.isPaused = true;
        finishRound(won);
        return true;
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

    /** Finds a clear location towards the upper-left map corner. */
    private Rectangle findSupplyPosition() {
        var world = mapManager.getWorldBounds();
        var collision = mapManager.getCollisionManager();

        for (float offset = 0; offset <= 640; offset += 32) {
            for (float dx = 0; dx <= offset; dx += 32) {
                float x = 96f + dx;
                float y = world.getHeight() - 144f - (offset - dx);

                Rectangle clear = new Rectangle(
                        x - 40f, y - 40f, 128f, 128f);

                if (clear.x < 0 || clear.y < 0
                        || clear.x + clear.width > world.getWidth()
                        || clear.y + clear.height > world.getHeight()
                        || collision.collidesWith(clear)) {
                    continue;
                }

                return new Rectangle(x, y, 48f, 40f);
            }
        }
        return null;
    }

    private boolean nearSupply() {
        if (supplyBounds == null) return false;

        float dx = player.getX() + player.getWidth()/2f
                - supplyBounds.x - supplyBounds.width/2f;
        float dy = player.getY() + player.getHeight()/2f
                - supplyBounds.y - supplyBounds.height/2f;

        return dx*dx + dy*dy <= SupplyStation.RANGE*SupplyStation.RANGE;
    }

    private boolean updateSupply(float delta, boolean moving,
            boolean attacked) {
        if (supplyBounds == null || timer.isFinished()
                || vitals.isOverwhelmed()) return false;

        if (supply.update(delta,
                Gdx.input.isKeyPressed(Input.Keys.R),
                nearSupply(), moving, attacked)) {
            bag.addItem(new Oats(SupplyStation.OATS,
                    uk.ac.york.eng1.goosepatrol.item.GameplayBalance.OATS_RADIUS));
            bag.addItem(new Bread(SupplyStation.BREAD,
                    uk.ac.york.eng1.goosepatrol.item.GameplayBalance.BREAD_RADIUS));

            eventMessage = "Resupplied: +5 Oats / +2 Bread";
            eventMessageTime = 3f;
            uk.ac.york.eng1.goosepatrol.audio.GameAudio
                    .playSound("audio/event.wav", 0.5f);
            return true;
        }
        return false;
    }

    private Rectangle nearbyTrainingTarget(float width, float height) {
        Rectangle origin = player.getBoundingRectangle();
        List<Rectangle> occupied = new ArrayList<>();
        occupied.add(origin);
        for (Geese goose : geese) {
            occupied.add(goose.getBoundingRectangle());
        }

        return mapManager.createSpawnPositionFinder(new Random())
                .findNearby(origin, width, height, occupied)
                .map(p -> new Rectangle(p.x,p.y,width,height))
                .orElse(null);
    }

    private void prepareTrainingPickup() {
        Rectangle target = nearbyTrainingTarget(32f,32f);
        if (target != null) {
            collectibles.placeTrainingPickup(
                    new GoldenCorn(3),target.x,target.y);
        } else {
            collectibles.spawn(
                    List.of(new GoldenCorn(3)),
                    mapManager.createSpawnPositionFinder(new Random()),
                    List.of(player.getBoundingRectangle()));
        }
    }

    private void prepareTrainingSupply() {
        supplyBounds = findSupplyPosition();
        radarVisible = true;
        if (supplyBounds == null) return;

        var pixel = new com.badlogic.gdx.graphics.Pixmap(
                1,1,com.badlogic.gdx.graphics.Pixmap.Format.RGBA8888);
        pixel.setColor(Color.WHITE);
        pixel.fill();
        supplyPixel = new Texture(pixel);
        pixel.dispose();
    }

    private void supplyRect(SpriteBatch batch, Color color,
            float x, float y, float w, float h) {
        batch.setColor(color);
        batch.draw(supplyPixel, x, y, w, h);
        batch.setColor(Color.WHITE);
    }

    private void drawSupply(SpriteBatch batch) {
        if (supplyBounds == null) return;

        float x = supplyBounds.x;
        float y = supplyBounds.y;

        supplyRect(batch, new Color(0.15f,0.12f,0.08f,0.5f),
                x-4,y-4,56,12);
        supplyRect(batch, Color.valueOf("432E20"), x,y,48,40);
        supplyRect(batch, Color.valueOf("916237"), x+3,y+3,42,34);
        supplyRect(batch, Color.valueOf("C79B59"), x+3,y+29,42,8);
        supplyRect(batch, Color.valueOf("684322"), x+8,y+3,5,34);
        supplyRect(batch, Color.valueOf("684322"), x+35,y+3,5,34);
        supplyRect(batch, Color.valueOf("E8CB72"), x+20,y+20,8,9);

        var font = game.getFont(16);
        font.setColor(Color.GOLD);
        font.draw(batch, "SUPPLIES", x-25,y+65,
                98f, com.badlogic.gdx.utils.Align.center,false);
        font.setColor(Color.WHITE);

        if (tutorialMode) {
            itemEffects.drawRing(batch,x+24f,y+20f,
                    38f,Color.GOLD,0.8f);
        }

        if (!nearSupply()) return;

        String prompt = supply.cooldown() > 0f
                ? "Restocking: " + (int)Math.ceil(supply.cooldown()) + "s"
                : "Hold R to resupply";

        supplyRect(batch, Color.valueOf("17271E"),
                x-70,y+73,188,48);
        font.draw(batch,prompt,x-65,y+113,178f,
                com.badlogic.gdx.utils.Align.center,false);

        supplyRect(batch,Color.DARK_GRAY,x-60,y+82,168,8);
        supplyRect(batch,Color.GOLD,x-60,y+82,
                168*supply.progress(),8);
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

    /** Returns the active training objective in world coordinates. */
    private Rectangle trainingTarget() {
        return switch (tutorial.getStep()) {
            case FEED -> geese.isEmpty() ? null
                    : geese.get(0).getBoundingRectangle();
            case COLLECT -> collectibles.getPickups().isEmpty() ? null
                    : collectibles.getPickups().get(0).bounds();
            case RESUPPLY -> supplyBounds;
            default -> null;
        };
    }

    private void drawTrainingArrow(SpriteBatch batch) {
        Rectangle target = trainingTarget();
        if (target == null) return;

        Rectangle pb = player.getBoundingRectangle();
        float px = pb.x + pb.width/2f;
        float py = pb.y + pb.height/2f;
        float dx = target.x + target.width/2f - px;
        float dy = target.y + target.height/2f - py;
        float distance = (float)Math.hypot(dx,dy);

        if (distance < 52f
                || (tutorial.getStep() == TutorialProgress.Step.RESUPPLY
                    && nearSupply())) return;

        float ux = dx/distance;
        float uy = dy/distance;
        float radius = 43f + 3f*(float)Math.sin(visualTime*5f);
        float ax = px + ux*radius;
        float ay = py + uy*radius;
        float angle = (float)Math.toDegrees(Math.atan2(dy,dx));

        float pulse = 0.85f + 0.15f*(float)Math.sin(visualTime*5f);

        drawTrainingChevron(batch,ax,ay,angle,pulse);
        drawTrainingChevron(batch,ax+ux*13f,ay+uy*13f,angle,pulse);

        batch.setColor(Color.WHITE);
    }

    private void drawTrainingChevron(SpriteBatch batch,
            float x,float y,float angle,float alpha) {
        String[] pixels = {
            "1100000",
            "1110000",
            "0111000",
            "0011100",
            "0001110",
            "0000111",
            "0001110",
            "0011100",
            "0111000",
            "1110000",
            "1100000"
        };

        float size = 1.65f;
        float radians = (float)Math.toRadians(angle);
        float cos = (float)Math.cos(radians);
        float sin = (float)Math.sin(radians);

        for (int pass=0;pass<2;pass++) {
            batch.setColor(pass==0
                    ? new Color(0.22f,0.17f,0.05f,alpha)
                    : new Color(1f,0.85f,0.25f,alpha));

            float block = pass==0 ? size+1.4f : size+0.1f;

            for (int row=0;row<pixels.length;row++) {
                for (int col=0;col<pixels[row].length();col++) {
                    if (pixels[row].charAt(col)!='1') continue;

                    float dx = (col-3)*size;
                    float dy = (5-row)*size;
                    float px = x+dx*cos-dy*sin;
                    float py = y+dx*sin+dy*cos;

                    batch.draw(tutorialPanelTexture,
                        px-block/2f,py-block/2f,
                        block/2f,block/2f,
                        block,block,1f,1f,angle,
                        0,0,1,1,false,false);
                }
            }
        }
    }

    private void trainingKey(SpriteBatch batch,String label,
            float x,float y,float w,boolean relevant,boolean pressed) {
        batch.setColor(pressed ? Color.valueOf("F5D66B")
                : relevant ? Color.valueOf("D7BE68")
                : Color.valueOf("65776A"));
        batch.draw(tutorialPanelTexture,x,y,w,32f);

        batch.setColor(pressed ? Color.valueOf("E2B83F")
                : Color.valueOf("24372C"));
        batch.draw(tutorialPanelTexture,x+2f,y+2f,w-4f,28f);
        batch.setColor(Color.WHITE);

        var font = game.getFont(16);
        font.setColor(pressed ? Color.valueOf("26331E")
                : relevant ? Color.WHITE : Color.LIGHT_GRAY);
        font.draw(batch,label,x,y+22f,w,
                com.badlogic.gdx.utils.Align.center,false);
        font.setColor(Color.WHITE);
    }

    private void drawTrainingControls(SpriteBatch batch,
            float width,float height) {
        var step = tutorial.getStep();
        if (step == TutorialProgress.Step.COMPLETE) return;

        float x = width-194f;
        float y = height-220f;

        batch.setColor(Color.valueOf("17291F"));
        batch.draw(tutorialPanelTexture,x-10f,y-264f,184f,306f);
        batch.setColor(Color.WHITE);

        var font = game.getFont(16);
        font.setColor(Color.GOLD);
        font.draw(batch,"CONTROLS",x,y+32f,164f,
                com.badlogic.gdx.utils.Align.center,false);
        font.setColor(Color.WHITE);

        boolean movement = step == TutorialProgress.Step.MOVE
                || step == TutorialProgress.Step.FEED
                || step == TutorialProgress.Step.SPRINT
                || step == TutorialProgress.Step.COLLECT
                || step == TutorialProgress.Step.RESUPPLY;

        trainingKey(batch,"W",x+65f,y-20f,34f,movement,
                Gdx.input.isKeyPressed(Input.Keys.W)
                || Gdx.input.isKeyPressed(Input.Keys.UP));
        trainingKey(batch,"A",x+27f,y-58f,34f,movement,
                Gdx.input.isKeyPressed(Input.Keys.A)
                || Gdx.input.isKeyPressed(Input.Keys.LEFT));
        trainingKey(batch,"S",x+65f,y-58f,34f,movement,
                Gdx.input.isKeyPressed(Input.Keys.S)
                || Gdx.input.isKeyPressed(Input.Keys.DOWN));
        trainingKey(batch,"D",x+103f,y-58f,34f,movement,
                Gdx.input.isKeyPressed(Input.Keys.D)
                || Gdx.input.isKeyPressed(Input.Keys.RIGHT));

        trainingKey(batch,"SHIFT",x+27f,y-96f,110f,
                step == TutorialProgress.Step.SPRINT,
                Gdx.input.isKeyPressed(Input.Keys.SHIFT_LEFT)
                || Gdx.input.isKeyPressed(Input.Keys.SHIFT_RIGHT));

        trainingKey(batch,"1",x,y-134f,42f,
                step == TutorialProgress.Step.SELECT,
                Gdx.input.isKeyPressed(Input.Keys.NUM_1));

        trainingKey(batch,"LEFT CLICK",x+50f,y-134f,114f,
                step == TutorialProgress.Step.FEED,
                Gdx.input.isButtonPressed(Input.Buttons.LEFT));

        trainingKey(batch,"R",x,y-172f,78f,
                step == TutorialProgress.Step.RESUPPLY,
                Gdx.input.isKeyPressed(Input.Keys.R));

        trainingKey(batch,"TAB",x+86f,y-172f,78f,
                step == TutorialProgress.Step.RESUPPLY,
                Gdx.input.isKeyPressed(Input.Keys.TAB));

        trainingKey(batch,"Q",x,y-210f,78f,
                step == TutorialProgress.Step.SWITCH
                    && !tutorial.previousDemonstrated(),
                Gdx.input.isKeyPressed(Input.Keys.Q));

        trainingKey(batch,"E",x+86f,y-210f,78f,
                step == TutorialProgress.Step.SWITCH
                    && !tutorial.nextDemonstrated(),
                Gdx.input.isKeyPressed(Input.Keys.E));

        trainingKey(batch,"ESC - Skip",x,y-248f,164f,false,
                Gdx.input.isKeyPressed(Input.Keys.ESCAPE));
    }

    /** Unified actual and predicted feeding progress. */
    /** Compact pixel-style feeding progress and boss marker. */
    private void drawFeedSegments(SpriteBatch batch,
            Geese goose, int predicted) {
        Rectangle bounds = goose.getBoundingRectangle();
        int required = Math.max(1,goose.getRequiredFeeds());
        int completed = goose.getCompletedFeeds();
        boolean boss = goose.isBoss();

        float width = boss ? 64f : 36f;
        float x = bounds.x+bounds.width/2f-width/2f;
        float y = bounds.y+bounds.height+13f;
        float cell = width/required;
        float height = boss ? 6f : 5f;

        Texture pixel = progressPixel;

        batch.setColor(boss
                ? Color.valueOf("B99A50")
                : Color.valueOf("26382B"));
        batch.draw(pixel,x-1f,y-1f,width+2f,height+2f);

        for (int i=0;i<required;i++) {
            batch.setColor(i<completed
                    ? Color.valueOf(boss ? "D8B45D" : "8BC65B")
                    : i<predicted
                    ? Color.valueOf("E5E6AD")
                    : Color.valueOf("465649"));

            batch.draw(pixel,x+i*cell,y,cell-1f,height);
        }

        if (boss) {
            // Small pixel crown above the boss progress bar.
            float cx = x+width/2f;
            float cy = y+height+4f;
            String[] crown = {
                "100010001",
                "110111011",
                "111111111",
                "011111110",
                "011111110"
            };

            batch.setColor(Color.valueOf("604822"));
            batch.draw(pixel,cx-8f,cy-1f,16f,10f);

            batch.setColor(Color.valueOf("E8C45C"));
            for (int row=0;row<crown.length;row++) {
                for (int col=0;col<crown[row].length();col++) {
                    if (crown[row].charAt(col)=='1') {
                        batch.draw(pixel,
                                cx+(col-4)*1.5f-0.75f,
                                cy+(4-row)*1.5f,
                                1.5f,1.5f);
                    }
                }
            }
        }

        batch.setColor(Color.WHITE);
    }

    private void draw() {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);

        OrthographicCamera camera = mapManager.getCamera();

        updateWorldCamera();

        mapManager.render();
        player.draw(camera.combined);

        SpriteBatch batch = game.getBatch();

        // Draw geese using the world camera.
        batch.setProjectionMatrix(camera.combined);
        batch.begin();

        drawSupply(batch);

        for (var pickup : collectibles.getPickups()) {
            float bob = (float) Math.sin(visualTime * 3f) * 4f;

            batch.draw(itemIcons.get(pickup.item()),
                    pickup.x(), pickup.y() + bob, 32f, 32f);

            if (tutorialMode) {
                itemEffects.drawRing(batch,
                    pickup.x()+16f,pickup.y()+16f,
                    28f,Color.GOLD,0.8f);
                game.getFont(16).setColor(Color.GOLD);
                game.getFont(16).draw(batch,"COLLECT THIS",
                    pickup.x()-44f,pickup.y()+60f,
                    120f,com.badlogic.gdx.utils.Align.center,false);
                game.getFont(16).setColor(Color.WHITE);
            }
        }

        for (Geese goose : geese) {
            var charge = gooseCharges.get(goose);
            var approach = goosePressureStates.get(goose);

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
                    || (approach != null && approach.isWarning());

            if (warning) {
                batch.setColor(1f, 0.88f, 0.65f, 1f);
            }

            if (charge != null && charge.wingsOpen()) {
                goose.drawApproach(
                        charge.getState() ==
                            uk.ac.york.eng1.goosepatrol.mechanics
                                .GooseCharge.State.CHARGE,
                        charge.getDirectionX(),
                        charge.getDirectionY());
            } else {
                goose.draw();
            }

            batch.setColor(Color.WHITE);

            if (tutorialMode && !goose.getFlownAway()) {
                Rectangle target = goose.getBoundingRectangle();
                float cx = target.x + target.width / 2f;
                float cy = target.y + target.height / 2f;

                itemEffects.drawRing(batch, cx, cy,
                        34f, Color.GOLD, 0.8f);

                float labelY = target.y + target.height + 25f;
                batch.setColor(Color.valueOf("B6A365"));
                batch.draw(tutorialPanelTexture,cx-74f,labelY,148f,24f);
                batch.setColor(Color.valueOf("17291F"));
                batch.draw(tutorialPanelTexture,cx-73f,labelY+1f,146f,22f);
                batch.setColor(Color.WHITE);
                game.getFont(16).setColor(Color.GOLD);
                game.getFont(16).draw(batch,"Training Goose",
                        cx-74f,labelY+18f,148f,
                        com.badlogic.gdx.utils.Align.center,false);
                game.getFont(16).setColor(Color.WHITE);
            }

            if (warning) {
                game.getFont(16).setColor(Color.ORANGE);
                game.getFont(16).draw(batch, "!",
                        goose.getBoundingRectangle().x + goose.getBoundingRectangle().width / 2f - 3f,
                        goose.getY() + goose.getBoundingRectangle().height + 18f);
                game.getFont(16).setColor(Color.WHITE);
            }
        }

        if (pressureNumberTime > 0f) {
            game.getFont(16).setColor(Color.ORANGE);
            game.getFont(16).draw(batch,
                    "-" + lastPressure + " CALM",
                    player.getX(),
                    player.getY() + 42f
                            + (0.8f - pressureNumberTime) * 25f);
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

        for (Geese goose : geese) {
            if (!goose.getFlownAway()) {
                drawFeedSegments(batch, goose,
                        goose.getCompletedFeeds());
            }
        }

        // Preview both casting distance and the selected item's effect.
        if (state == GameState.RUNNING
                && (!tutorialMode || tutorial.allowsFeeding())
                && inventoryView.hoveredSlot() < 0) {

            Item selected = bag.getSelected();

            float radius = uk.ac.york.eng1.goosepatrol.item
                    .GameplayBalance.targetRadius(selected);

            if (radius > 0 && selected.getUses() > 0) {
                Vector3 cursor = camera.unproject(
                        new Vector3(Gdx.input.getX(),
                                Gdx.input.getY(), 0));

                float px = player.getX() + player.getWidth() / 2f;
                float py = player.getY() + player.getHeight() / 2f;

                boolean inRange = uk.ac.york.eng1.goosepatrol.item
                        .GameplayBalance.withinCastRange(
                                px, py, cursor.x, cursor.y);

                boolean food = selected instanceof Oats
                        || selected instanceof Bread
                        || selected instanceof GoldenCorn;

                var targets = inRange
                        ? uk.ac.york.eng1.goosepatrol.item
                            .FeedingTargets.select(
                                selected,cursor.x,cursor.y,geese)
                        : java.util.List.<uk.ac.york.eng1.goosepatrol.item
                            .Feedable>of();

                tactical.drawTargeting(
                        batch, game.getFont(16),
                        px, py, cursor.x, cursor.y,
                        uk.ac.york.eng1.goosepatrol.item
                                .GameplayBalance.CAST_RANGE,
                        radius, inRange,
                        !food || !targets.isEmpty());

                for (var target : targets) {
                    if (!(target instanceof Geese goose)) continue;

                    Rectangle bounds = goose.getBoundingRectangle();
                    float cx = bounds.x+bounds.width/2f;
                    float cy = bounds.y+bounds.height/2f;

                    itemEffects.drawRing(batch,cx,cy,
                            Math.max(bounds.width,bounds.height)/2f+5f,
                            Color.valueOf("B6DC87"),0.65f);

                    int current = goose.getCompletedFeeds();
                    int required = goose.getRequiredFeeds();
                    int next = Math.min(required,current
                            + (selected instanceof GoldenCorn ? 3 : 1));

                    drawFeedSegments(batch, goose, next);
                }
            }
        }

        if (tutorialMode) drawTrainingArrow(batch);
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
                waveManager.getWaveCount(), totalWaves, geese.size());

        inventoryView.draw(batch, game.getFont(16));

        if (radarVisible && state == GameState.RUNNING
                && (!tutorialMode
                    || tutorial.getStep() == TutorialProgress.Step.RESUPPLY)) {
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
                    16f, 42f, 128f, 102f,
                    mapManager.getWorldBounds().getWidth(),
                    mapManager.getWorldBounds().getHeight(),
                    player.getBoundingRectangle(),
                    gooseMarkers, pickupMarkers,
                    mapManager.getCollisionManager().getCollisionAreas(),
                    supplyBounds,supply.cooldown());
        }

        if (performanceVisible) {
            game.getFont(16).setColor(Color.WHITE);
            game.getFont(16).draw(batch,
                    "FPS: " + displayedFps
                    + " | Max frame: " + Math.round(displayedWorstMs)
                    + "ms | F3",
                    16f,190f);
        }

        itemEffects.drawStatus(
                batch, game.getFont(16), 16f, 216f);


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

        if (tutorialMode) {
            float tw = uk.ac.york.eng1.goosepatrol.ui.UiScale.width();
            float th = uk.ac.york.eng1.goosepatrol.ui.UiScale.height();

            float panelWidth = Math.min(580f, tw - 48f);
            float panelX = (tw - panelWidth) / 2f;
            float panelY = th - 204f;
            drawTrainingControls(batch,tw,th);

            batch.setColor(0.08f, 0.13f, 0.10f, 1f);
            batch.draw(tutorialPanelTexture,
                    panelX, panelY, panelWidth, 116f);

            batch.setColor(0.85f, 0.73f, 0.28f, 1f);
            batch.draw(tutorialPanelTexture,
                    panelX, panelY + 112f, panelWidth, 4f);
            batch.setColor(Color.WHITE);

            var step = tutorial.getStep();
            var heading = game.getFont(24);
            heading.setColor(Color.GOLD);
            heading.draw(batch,
                    step == TutorialProgress.Step.COMPLETE
                        ? "TRAINING COMPLETE"
                        : "STEP " + (step.ordinal()+1) + " / " + TutorialProgress.Step.COMPLETE.ordinal()
                          + "  -  " + (step == TutorialProgress.Step.SWITCH
                              ? "SWITCH ITEMS" : step.name()),
                    panelX + 12f, panelY + 100f,
                    panelWidth - 24f,
                    com.badlogic.gdx.utils.Align.center, true);
            heading.setColor(Color.WHITE);

            game.getFont(16).draw(batch,
                    tutorial.instruction(),
                    panelX + 20f, panelY + 70f,
                    panelWidth - 40f,
                    com.badlogic.gdx.utils.Align.center, true);

            if (step == TutorialProgress.Step.COMPLETE) {
                game.getFont(16).draw(batch,
                    "TAB: Map | P / ESC: Pause | SHIFT: Sprint",
                    panelX+12f,panelY+39f,panelWidth-24f,
                    com.badlogic.gdx.utils.Align.center,true);
            }

            game.getFont(16).draw(batch,
                    step == TutorialProgress.Step.COMPLETE
                        ? "ENTER / ESC: Continue"
                        : "No time limit  |  ESC: Skip tutorial",
                    panelX + 12f, panelY + 18f,
                    panelWidth - 24f,
                    com.badlogic.gdx.utils.Align.center, true);
        }

        batch.end();
    }
}
