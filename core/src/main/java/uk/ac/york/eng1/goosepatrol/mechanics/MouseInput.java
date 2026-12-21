// A2: Modified inherited source; original A1 code retained in Git history.
package uk.ac.york.eng1.goosepatrol.mechanics;

import com.badlogic.gdx.graphics.g2d.PolygonSprite;
import uk.ac.york.eng1.goosepatrol.item.Inventory;

/** Processes mouse input for gameplay. */
public class MouseInput implements ControlsInput {


    @Override
    public void playerInput(int key, PolygonSprite player, Inventory inventory) {

    }

    @Override
    public boolean processInput(int key, PolygonSprite player, Inventory inventory) {
        return false;
    }
}
