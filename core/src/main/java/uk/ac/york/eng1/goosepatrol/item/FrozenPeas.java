package uk.ac.york.eng1.goosepatrol.item;

import uk.ac.york.eng1.goosepatrol.effects.EffectManager;
import uk.ac.york.eng1.goosepatrol.effects.EffectType;

/** A2: Frozen Peas gameplay item. */
public final class FrozenPeas extends EffectItem {

    public FrozenPeas(int uses, EffectManager effects) {
        super("Frozen Peas", uses, effects,
                EffectType.GOOSE_SLOW, 6f);
    }
}
