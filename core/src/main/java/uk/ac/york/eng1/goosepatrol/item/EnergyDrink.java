package uk.ac.york.eng1.goosepatrol.item;

import uk.ac.york.eng1.goosepatrol.effects.EffectManager;
import uk.ac.york.eng1.goosepatrol.effects.EffectType;

/** A2: Energy Drink gameplay item. */
public final class EnergyDrink extends EffectItem {

    public EnergyDrink(int uses, EffectManager effects) {
        super("Energy Drink", uses, effects,
                EffectType.PLAYER_BOOST, 8f);
    }
}
