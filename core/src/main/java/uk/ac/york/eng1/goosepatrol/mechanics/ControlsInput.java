// A2: Modified inherited source; original A1 code retained in Git history.
package uk.ac.york.eng1.goosepatrol.mechanics;

import com.badlogic.gdx.graphics.g2d.PolygonSprite;
import uk.ac.york.eng1.goosepatrol.item.Inventory;

/** Provides shared gameplay control configuration. */
public interface ControlsInput {

    void playerInput(int key, PolygonSprite player, Inventory inventory);

    boolean processInput(int key, PolygonSprite player, Inventory inventory);

}
