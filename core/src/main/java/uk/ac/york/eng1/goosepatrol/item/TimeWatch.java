package uk.ac.york.eng1.goosepatrol.item;

import uk.ac.york.eng1.goosepatrol.effects.EffectManager;
import uk.ac.york.eng1.goosepatrol.effects.EffectType;

/** A2: Time Watch gameplay item. */
public final class TimeWatch extends EffectItem {

    public TimeWatch(int uses, EffectManager effects) {
        super("Time Watch", uses, effects,
                EffectType.GOOSE_FREEZE, 4f);
    }
}
