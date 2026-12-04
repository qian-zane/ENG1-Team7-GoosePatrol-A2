package uk.ac.york.eng1.goosepatrol.item;

import uk.ac.york.eng1.goosepatrol.effects.AreaEffects;
import uk.ac.york.eng1.goosepatrol.effects.EffectType;

/** A2: Picnic Basket area effect. */
public final class PicnicBasket extends AreaItem {

    public PicnicBasket(int uses, AreaEffects areas) {
        super("Picnic Basket", uses, areas,
                EffectType.FEEDING_ZONE, 100f, 6f);
    }
}
