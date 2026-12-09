package uk.ac.york.eng1.goosepatrol.item;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.math.Vector3;

/**
 * Handles inventory selection and item use.
 */
public class ItemInput {

    private final Inventory bag;
    private final Camera cam;
    private final Vector3 pos;

    public record UseFeedback(
            Item item, float x, float y,
            boolean successful, String message) {

        public UseFeedback(Item item, float x, float y,
                boolean successful) {
            this(item, x, y, successful,
                    successful ? "used!" : "not used");
        }
    }

    private UseFeedback feedback;

    public UseFeedback pollFeedback() {
        UseFeedback result = feedback;
        feedback = null;
        return result;
    }

    /**
     * Creates input handling for the inventory.
     *
     * @param bag inventory to control
     * @param cam camera used to draw the map
     */
    public ItemInput(Inventory bag, Camera cam) {
        this.bag = bag;
        this.cam = cam;
        this.pos = new Vector3();
    }

    /**
     * Handles numeric selection, cyclic selection and left-click item use.
     */

public void update() {
        update(false);
    }

    public void update(boolean blockWorldClick) {
        update(blockWorldClick, 0f, 0f, false);
    }

    public void update(boolean blockWorldClick,
            float playerX, float playerY) {
        update(blockWorldClick, playerX, playerY, true);
    }

    private void update(boolean blockWorldClick,
            float playerX, float playerY, boolean limitRange) {
        updateSelection();
        useSelected(blockWorldClick,playerX,playerY,limitRange);
    }

    /** Applies keyboard inventory selection before item use. */
    public void updateSelection() {
        for (int i = 0; i < 9; i++) {
            if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_1 + i)) {
                this.bag.select(i);
            }
        }

        // A2: allow direct selection of the tenth inventory slot.
        if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_0)) {
            this.bag.select(9);
        }

        // A2: cyclic selection supports inventories of any size.
        if (Gdx.input.isKeyJustPressed(Input.Keys.Q)) {
            this.bag.selectPrevious();
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.E)) {
            this.bag.selectNext();
        }


    }

    public void useSelected(boolean blockWorldClick,
            float playerX,float playerY) {
        useSelected(blockWorldClick,playerX,playerY,true);
    }

    private void useSelected(boolean blockWorldClick,
            float playerX,float playerY,boolean limitRange) {
        if (!blockWorldClick
                && Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
            this.pos.set(Gdx.input.getX(), Gdx.input.getY(), 0);

            // Convert the screen position to map coordinates.
            this.cam.unproject(this.pos);


            Item selected = bag.getSelected();
            boolean targeted = GameplayBalance.isTargeted(selected);

            boolean inRange = !limitRange || !targeted
                    || GameplayBalance.withinCastRange(
                            playerX, playerY, pos.x, pos.y);

            boolean depleted = selected.getUses() <= 0;
            boolean successful = inRange && bag.use(pos.x, pos.y);

            String message = successful ? "used!"
                    : depleted ? "unavailable"
                    : !inRange ? "out of range"
                    : "no target or effect already active";

            feedback = new UseFeedback(
                    selected,
                    !successful && limitRange ? playerX : pos.x,
                    !successful && limitRange ? playerY : pos.y,
                    successful, message);

        }
    }
}
