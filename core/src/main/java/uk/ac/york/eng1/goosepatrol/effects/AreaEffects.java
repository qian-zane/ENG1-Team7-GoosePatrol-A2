package uk.ac.york.eng1.goosepatrol.effects;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

/**
 * A2: Stores temporary effects centred on world positions.
 */
public final class AreaEffects {

    public record Area(float x, float y, float radius) {

        public Area {
            if (!Float.isFinite(x) || !Float.isFinite(y)
                    || !Float.isFinite(radius) || radius <= 0f) {
                throw new IllegalArgumentException("Invalid effect area");
            }
        }

        public boolean contains(float targetX, float targetY) {
            double dx = (double) targetX - x;
            double dy = (double) targetY - y;
            return dx * dx + dy * dy <= (double) radius * radius;
        }
    }

    private final EffectManager effects;

    private final Map<EffectType, Area> areas =
            new EnumMap<>(EffectType.class);

    public AreaEffects(EffectManager effects) {
        this.effects = Objects.requireNonNull(effects);
    }

    public boolean activate(EffectType type, float x, float y,
            float radius, float duration) {

        Area area = new Area(x, y, radius);

        if (effects.isActive(type)) {
            return false;
        }

        effects.activate(type, duration);
        areas.put(type, area);
        return true;
    }

    public Area getArea(EffectType type) {
        return effects.isActive(type) ? areas.get(type) : null;
    }

    public boolean affects(EffectType type, float x, float y) {
        Area area = getArea(type);
        return area != null && area.contains(x, y);
    }

    public void removeExpired() {
        areas.keySet().removeIf(type -> !effects.isActive(type));
    }

    public void clear() {
        areas.clear();
    }
}
