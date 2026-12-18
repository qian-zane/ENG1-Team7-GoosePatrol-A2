// A2: New source file introduced during Assessment 2.
package uk.ac.york.eng1.goosepatrol.mechanics;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import java.util.*;
import java.util.function.Predicate;

/** Cached A-star navigation using the complete goose footprint. */
public final class ObstacleSteering {
    private static final int CELL = 16;
    private final ArrayDeque<Vector2> route = new ArrayDeque<>();
    private float goalX, goalY;
    private int retry;
    private final Rectangle collisionProbe = new Rectangle();
    private final Rectangle searchPosition = new Rectangle();
    private static final int[] SIDES = {1, -1};
    private long nextVisibilityCheck;
    private long nextPlan;
    private boolean directVisible;
    private static final long VISIBILITY_INTERVAL = 200_000_000L;
    private static final long PLAN_INTERVAL = 500_000_000L;
    private final long stagger =
            java.util.concurrent.ThreadLocalRandom.current()
                    .nextLong(100_000_000L);

    private record Node(int x, int y) {}
    private record Entry(Node node, float priority) {}

    public void reset() {
        route.clear();
        retry = 0;
        nextVisibilityCheck = 0L;
        nextPlan = 0L;
        directVisible = false;
    }

    private boolean clear(Rectangle b, float x, float y,
                          Predicate<Rectangle> blocked) {
        float dx = x-b.x, dy = y-b.y;
        int steps = Math.max(1,
                (int)Math.ceil(Math.hypot(dx,dy)/4f));
        Rectangle probe = collisionProbe.set(b);

        for (int i=1;i<=steps;i++) {
            probe.x = b.x+dx*i/steps;
            probe.y = b.y+dy*i/steps;
            if (blocked.test(probe)) return false;
        }
        return true;
    }

    private float heuristic(Node n, float x, float y) {
        return (float)Math.hypot(n.x()*CELL-x,n.y()*CELL-y);
    }

    private void plan(Rectangle b, float tx, float ty,
                      Predicate<Rectangle> blocked) {
        route.clear();

        var open = new PriorityQueue<Entry>(
                Comparator.comparingDouble(Entry::priority));
        var costs = new HashMap<Node,Float>();
        var parents = new HashMap<Node,Node>();
        var closed = new HashSet<Node>();

        int sx = Math.round(b.x/CELL);
        int sy = Math.round(b.y/CELL);

        for (int x=sx-2;x<=sx+2;x++) {
            for (int y=sy-2;y<=sy+2;y++) {
                if (!clear(b,x*CELL,y*CELL,blocked)) continue;
                Node n = new Node(x,y);
                float cost = (float)Math.hypot(
                        x*CELL-b.x,y*CELL-b.y);
                costs.put(n,cost);
                open.add(new Entry(n,cost+heuristic(n,tx,ty)));
            }
        }

        Node best = null;
        float nearest = Float.POSITIVE_INFINITY;

        while (!open.isEmpty() && closed.size()<15000) {
            Node n = open.poll().node();
            if (!closed.add(n)) continue;

            Rectangle at = searchPosition.set(
                    n.x()*CELL,n.y()*CELL,b.width,b.height);

            float h = heuristic(n,tx,ty);

            if (h<nearest) {
                nearest=h;
                best=n;
            }

            if ((closed.size() % 8 == 1 || h <= CELL * 2f)
                    && clear(at,tx,ty,blocked)) {
                best=n;
                break;
            }

            for (int dx=-1;dx<=1;dx++) {
                for (int dy=-1;dy<=1;dy++) {
                    if (dx==0 && dy==0) continue;

                    Node next = new Node(n.x()+dx,n.y()+dy);
                    if (closed.contains(next)) continue;

                    if (!clear(at,next.x()*CELL,
                            next.y()*CELL,blocked)) continue;

                    float cost = costs.get(n)
                            + CELL*(float)Math.hypot(dx,dy);

                    if (cost>=costs.getOrDefault(
                            next,Float.POSITIVE_INFINITY)) continue;

                    costs.put(next,cost);
                    parents.put(next,n);
                    open.add(new Entry(next,
                            cost+heuristic(next,tx,ty)));
                }
            }
        }

        for (Node n=best;n!=null;n=parents.get(n)) {
            route.addFirst(new Vector2(n.x()*CELL,n.y()*CELL));
        }

        goalX=tx;
        goalY=ty;
        retry=30;
    }

    public float direction(Rectangle b, float dx, float dy,
                           float step, Predicate<Rectangle> blocked) {
        float direct=(float)Math.atan2(dy,dx);
        float tx=b.x+dx, ty=b.y+dy;

        if (step<=0f) return direct;

        long now = System.nanoTime();

        if (now >= nextVisibilityCheck) {
            directVisible = clear(b,tx,ty,blocked);
            nextVisibilityCheck =
                    now + VISIBILITY_INTERVAL + stagger;
        }

        if (directVisible && clear(b,
                b.x+(float)Math.cos(direct)*step,
                b.y+(float)Math.sin(direct)*step,blocked)) {
            route.clear();
            return direct;
        }

        if (now >= nextPlan && (route.isEmpty()
                || Math.hypot(tx-goalX,ty-goalY)>32f)) {
            plan(b,tx,ty,blocked);
            nextPlan = now + PLAN_INTERVAL + stagger;
        }

        while (!route.isEmpty()
                && route.peek().dst(b.x,b.y)<=step) {
            route.removeFirst();
        }

        if (!route.isEmpty()) {
            Vector2 next=route.peek();
            float angle = (float)Math.atan2(
                    next.y-b.y,next.x-b.x);

            if (clear(b,
                        b.x+(float)Math.cos(angle)*step,
                        b.y+(float)Math.sin(angle)*step,
                        blocked)) {
                return angle;
            }
            route.clear();
            directVisible = false;
        }

        // Local fallback for temporarily inaccessible targets.
        for (int i=0;i<=12;i++) {
            for (int side : SIDES) {
                float a=direct+side*i*(float)Math.PI/12f;
                if (clear(b,b.x+(float)Math.cos(a)*step,
                        b.y+(float)Math.sin(a)*step,blocked)) {
                    return a;
                }
            }
        }
        return direct;
    }
}
