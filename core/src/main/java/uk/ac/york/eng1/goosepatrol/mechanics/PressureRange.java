package uk.ac.york.eng1.goosepatrol.mechanics;

import com.badlogic.gdx.math.Rectangle;

/** A2: Shared rectangle-based pressure distance calculation. */
public final class PressureRange {

    public static final float NORMAL_REACH = 24f;
    public static final float CHARGE_REACH = 42f;

    private PressureRange() {}

    public static float distance(Rectangle a, Rectangle b) {
        float dx = Math.max(0f, Math.max(
                a.x - (b.x + b.width),
                b.x - (a.x + a.width)));

        float dy = Math.max(0f, Math.max(
                a.y - (b.y + b.height),
                b.y - (a.y + a.height)));

        return (float) Math.sqrt(dx * dx + dy * dy);
    }

    public static boolean within(
            Rectangle a, Rectangle b, float reach) {
        return reach >= 0f && distance(a, b) <= reach;
    }

    public static boolean normalPressureRange(
            Rectangle goose, Rectangle player) {
        return within(goose, player, NORMAL_REACH);
    }

    public static boolean rushPressureRange(
            Rectangle goose, Rectangle player) {
        return within(goose, player, CHARGE_REACH);
    }
}
