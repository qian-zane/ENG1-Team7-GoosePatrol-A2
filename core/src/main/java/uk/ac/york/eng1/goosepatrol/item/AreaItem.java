package uk.ac.york.eng1.goosepatrol.item;

import java.util.List;
import java.util.Objects;
import uk.ac.york.eng1.goosepatrol.effects.AreaEffects;
import uk.ac.york.eng1.goosepatrol.effects.EffectType;

/** A2: Places a temporary effect at the selected world position. */
public abstract class AreaItem extends Item {

    private final AreaEffects areas;
    private final EffectType type;
    private final float radius;
    private final float duration;

    protected AreaItem(String name, int uses, AreaEffects areas,
            EffectType type, float radius, float duration) {
        super(name, uses);
        this.areas = Objects.requireNonNull(areas);
        this.type = Objects.requireNonNull(type);
        this.radius = radius;
        this.duration = duration;
    }

    public float getTargetRadius() {
        return radius;
    }

    @Override
    protected boolean apply(float x, float y,
            List<? extends Feedable> geese) {
        return areas.activate(type, x, y, radius, duration);
    }
}
