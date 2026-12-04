package uk.ac.york.eng1.goosepatrol.item;

import uk.ac.york.eng1.goosepatrol.effects.EffectManager;
import uk.ac.york.eng1.goosepatrol.effects.EffectType;

/** A2: Temporarily repels geese near the player. */
public final class Umbrella extends EffectItem {

    public Umbrella(int uses, EffectManager effects) {
        super("Umbrella", uses, effects, EffectType.REPEL, 6f);
    }
}
