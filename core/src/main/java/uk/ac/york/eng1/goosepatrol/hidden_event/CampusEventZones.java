// A2: New source file introduced during Assessment 2.
package uk.ac.york.eng1.goosepatrol.hidden_event;

import java.util.List;
import uk.ac.york.eng1.goosepatrol.mechanics.PlayerVitals;

/**
 * Round-owned spatial hidden events.
 * Discovery is permanent, but individual benefits and hazards are bounded.
 */
public final class CampusEventZones {

    public static final float AMBUSH_DURATION=10f;
    public static final float RAIN_DURATION=12f;
    public static final int REST_BUDGET=25;

    public record Zone(float x,float y,float radius) {
        public boolean contains(float px,float py) {
            float dx=px-x,dy=py-y;
            return dx*dx+dy*dy<=radius*radius;
        }
    }

    private Zone ambush,rain,quiet;
    private float rainOriginX,rainOriginY;
    private float ambushRemaining,rainRemaining,restCredit;
    private int restored;

    public void discover(AdventureEvent.Type type,float x,float y) {
        switch(type) {
            case ANGRY_GEESE -> {
                if(ambush==null) {
                    ambush=new Zone(x,y,230f);
                    ambushRemaining=AMBUSH_DURATION;
                }
            }
            case RAIN -> {
                if(rain==null) {
                    rainOriginX=x;
                    rainOriginY=y;
                    rain=new Zone(x,y,120f);
                    rainRemaining=RAIN_DURATION;
                }
            }
            case RELAXATION_BREAK -> {
                if(quiet==null)
                    quiet=new Zone(x,y,85f);
            }
            default -> {}
        }
    }

    public Zone ambush() {
        return ambushRemaining>0f?ambush:null;
    }

    public Zone rain() {
        return rainRemaining>0f?rain:null;
    }

    public Zone quiet() {
        return restored<REST_BUDGET?quiet:null;
    }

    /** Centres a newly triggered ambush around the player. */
    public void recenterAmbush(float x,float y) {
        if(ambush()!=null)
            ambush=new Zone(x,y,230f);
    }

    public float ambushRemaining() {
        return ambushRemaining;
    }

    public float rainRemaining() {
        return rainRemaining;
    }

    public int restRemaining() {
        return REST_BUDGET-restored;
    }

    public List<Zone> puddles() {
        if(rain()==null) return List.of();

        return List.of(
                new Zone(rain.x(),rain.y(),48f),
                new Zone(rain.x()-72f,rain.y()+42f,38f),
                new Zone(rain.x()+68f,rain.y()-38f,42f));
    }

    public float playerMultiplier(float x,float y) {
        for(Zone puddle:puddles()) {
            if(puddle.contains(x,y)) return 0.7f;
        }
        return 1f;
    }

    public float gooseMultiplier(float x,float y) {
        return ambush()!=null && ambush.contains(x,y)
                ?1.3f:1f;
    }

    public void update(float delta,boolean paused,
            float x,float y,boolean moving,PlayerVitals vitals) {

        if(!Float.isFinite(delta) || delta<0f)
            throw new IllegalArgumentException("Invalid delta");

        if(paused) return;

        ambushRemaining=Math.max(0f,ambushRemaining-delta);
        rainRemaining=Math.max(0f,rainRemaining-delta);

        // Deterministic, slow drift based on active round time.
        if(rain()!=null) {
            float age=RAIN_DURATION-rainRemaining;
            float dx=48f*(float)Math.sin(age*0.24f);
            float dy=24f*(1f-(float)Math.cos(age*0.24f));
            rain=new Zone(rainOriginX+dx,
                    rainOriginY+dy,rain.radius());
        }

        if(quiet()==null || moving || !quiet.contains(x,y)
                || vitals.getComposure()>=100) {
            restCredit=0f;
            return;
        }

        restCredit+=delta*5f;

        int amount=Math.min(restRemaining(),
                Math.min(100-vitals.getComposure(),
                    (int)(restCredit+0.00001f)));

        if(amount>0) {
            vitals.restoreComposure(amount);
            restored+=amount;
            restCredit=Math.max(0f,restCredit-amount);
        }

        if(vitals.getComposure()>=100 || quiet()==null)
            restCredit=0f;
    }
}
