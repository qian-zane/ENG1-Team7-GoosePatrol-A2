package uk.ac.york.eng1.goosepatrol.item;

import java.util.List;
import java.util.Objects;
import uk.ac.york.eng1.goosepatrol.effects.EffectManager;
import uk.ac.york.eng1.goosepatrol.effects.EffectType;

/**
 * A2: An inventory item that activates a temporary gameplay effect.
 */
public abstract class EffectItem extends Item {

    private final EffectManager effects;
    private final EffectType type;
    private final float duration;

    protected EffectItem(String name, int uses,
            EffectManager effects, EffectType type, float duration) {

        super(name, uses);
        this.effects = Objects.requireNonNull(effects);
        this.type = Objects.requireNonNull(type);

        if (!Float.isFinite(duration) || duration <= 0f) {
            throw new IllegalArgumentException("Invalid duration");
        }

        this.duration = duration;
    }

    @Override
    protected boolean apply(float x, float y,
            List<? extends Feedable> geese) {

        if (effects.getRemaining(type) >= duration) {
            return false;
        }

        effects.activate(type, duration);
        return true;
    }
}
