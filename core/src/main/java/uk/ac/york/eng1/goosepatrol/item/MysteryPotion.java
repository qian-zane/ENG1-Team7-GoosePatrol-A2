package uk.ac.york.eng1.goosepatrol.item;

import java.util.List;
import java.util.Objects;
import java.util.Random;
import uk.ac.york.eng1.goosepatrol.effects.EffectManager;
import uk.ac.york.eng1.goosepatrol.effects.EffectType;

/** A2: Activates a randomly selected temporary effect. */
public final class MysteryPotion extends Item {

    private final EffectManager effects;
    private final Random random;

    public MysteryPotion(int uses, EffectManager effects, Random random) {
        super("Mystery Potion", uses);
        this.effects = Objects.requireNonNull(effects);
        this.random = Objects.requireNonNull(random);
    }

    @Override
    protected boolean apply(float x, float y,
            List<? extends Feedable> geese) {

        EffectType[] choices = {
            EffectType.PLAYER_BOOST,
            EffectType.GOOSE_SLOW,
            EffectType.GOOSE_FREEZE,
            EffectType.PLAYER_SLOW
        };

        float[] durations = {8f, 6f, 4f, 4f};

        var available = new java.util.ArrayList<Integer>();

        for (int i = 0; i < choices.length; i++) {
            if (!effects.isActive(choices[i])) {
                available.add(i);
            }
        }

        if (available.isEmpty()) {
            return false;
        }

        int index = available.get(random.nextInt(available.size()));
        effects.activate(choices[index], durations[index]);
        return true;
    }
}
