package uk.ac.york.eng1.goosepatrol.core;

/** Tracks demonstrated skills independently of competitive rounds. */
public final class TutorialProgress {
    public enum Step {
        MOVE, SELECT, FEED, SPRINT, COLLECT, RESUPPLY, COMPLETE
    }

    private Step step = Step.MOVE;
    private float distance;

    public Step getStep() { return step; }

    public void observe(float moved, boolean selected,
                        boolean fed, boolean sprinted) {
        observe(moved, selected, fed, sprinted, false, false);
    }

    public boolean allowsFeeding() {
        return step == Step.FEED;
    }

    public void observe(float moved, boolean selected,
                        boolean fed, boolean sprinted,
                        boolean collected, boolean resupplied) {
        switch (step) {
            case MOVE -> {
                distance += Math.max(0f, moved);
                if (distance >= 64f) step = Step.SELECT;
            }
            case SELECT -> {
                if (selected) step = Step.FEED;
            }
            case FEED -> {
                if (fed) {
                    step = Step.SPRINT;
                    distance = 0f;
                }
            }
            case SPRINT -> {
                if (sprinted) distance += Math.max(0f, moved);
                if (distance >= 64f) step = Step.COLLECT;
            }
            case COLLECT -> {
                if (collected) step = Step.RESUPPLY;
            }
            case RESUPPLY -> {
                if (resupplied) step = Step.COMPLETE;
            }
            case COMPLETE -> {}
        }
    }

    public String instruction() {
        return switch (step) {
            case MOVE -> "Use WASD or arrow keys to move a short distance.";
            case SELECT -> "Select Oats: press 1 or switch to the first food slot.";
            case FEED -> "Use oats. Aim at the marked goose and click until it is full.";
            case SPRINT -> "Hold SHIFT while moving with WASD to sprint.";
            case COLLECT -> "Walk over the highlighted item to collect it.";
            case RESUPPLY -> "Find supplies using the minimap. Stand nearby and hold R for 3 seconds.";
            case COMPLETE -> "Feed every wave before time runs out. Watch your composure!";
        };
    }
}
