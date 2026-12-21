// A2: New source file introduced during Assessment 2.
package uk.ac.york.eng1.goosepatrol.mechanics;

/** Animation state driven by resolved movement, not keyboard input. */
public final class PlayerAnimation {
    private float clock;
    private boolean walking;
    private boolean facingLeft;

    public void update(float delta,float dx,float dy,boolean sprinting) {
        walking = Math.hypot(dx,dy)>0.001f;
        if (dx < -0.001f) facingLeft = true;
        if (dx > 0.001f) facingLeft = false;
        clock = walking
                ? (clock+delta*(sprinting?1.8f:1f))%0.28f
                : 0f;
    }

    public int frame() {
        return walking && clock>=0.14f ? 1 : 0;
    }

    public boolean facingLeft() {
        return facingLeft;
    }
}
