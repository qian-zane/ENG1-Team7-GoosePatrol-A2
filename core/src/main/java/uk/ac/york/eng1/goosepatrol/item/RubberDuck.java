package uk.ac.york.eng1.goosepatrol.item;

import uk.ac.york.eng1.goosepatrol.effects.AreaEffects;
import uk.ac.york.eng1.goosepatrol.effects.EffectType;

/** A2: Rubber Duck area effect. */
public final class RubberDuck extends AreaItem {

    public RubberDuck(int uses, AreaEffects areas) {
        super("Rubber Duck", uses, areas,
                EffectType.DECOY, 180f, 8f);
    }
}
