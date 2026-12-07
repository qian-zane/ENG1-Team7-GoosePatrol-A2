package uk.ac.york.eng1.goosepatrol.effects;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

/**
 * A2: Tracks temporary effects using elapsed gameplay time.
 * Paused frames do not advance effect durations.
 */
public final class EffectManager {

    private final Map<EffectType, Float> remaining = new EnumMap<>(EffectType.class);

    public void activate(EffectType type, float duration) {
        Objects.requireNonNull(type);

        if (!Float.isFinite(duration) || duration <= 0) {
            throw new IllegalArgumentException(
                    "Duration must be positive and finite");
        }

        remaining.merge(type, duration, Math::max);
    }

    public boolean isActive(EffectType type) {
        return getRemaining(type) > 0;
    }

    public float getRemaining(EffectType type) {
        return remaining.getOrDefault(type, 0f);
    }

    public void update(float delta, boolean paused) {
        if (!Float.isFinite(delta) || delta < 0) {
            throw new IllegalArgumentException("Invalid delta");
        }

        if (paused) {
            return;
        }

        remaining.replaceAll(
                (type, time) -> Math.max(0f, time - delta));

        remaining.values().removeIf(time -> time <= 0f);
    }

    public float getPlayerSpeedMultiplier() {
        float multiplier = 1f;

        if (isActive(EffectType.PLAYER_BOOST)) {
            multiplier *= 1.5f;
        }

        if (isActive(EffectType.PLAYER_SLOW)) {
            multiplier *= 0.7f;
        }

        return multiplier;
    }

    public float getGooseSpeedMultiplier() {
        if (isActive(EffectType.GOOSE_FREEZE)) {
            return 0f;
        }

        float multiplier = 1f;

        if (isActive(EffectType.GOOSE_SLOW)) {
            multiplier *= 0.5f;
        }

        if (isActive(EffectType.GOOSE_BOOST)) {
            multiplier *= 1.3f;
        }

        return multiplier;
    }

    public float getGooseSpeedMultiplier(float dx, float dy) {
        float multiplier = getGooseSpeedMultiplier();

        if (isActive(EffectType.GOOSE_SLOW)
                && dx * dx + dy * dy > 120f * 120f) {
            multiplier *= 2f;
        }

        return multiplier;
    }

    public Map<EffectType, Float> getActiveEffects() {
        return Map.copyOf(remaining);
    }

    public void clear() {
        remaining.clear();
    }
}
