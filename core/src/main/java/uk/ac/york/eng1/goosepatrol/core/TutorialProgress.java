// A2: New source file introduced during Assessment 2.
package uk.ac.york.eng1.goosepatrol.core;

/** Tracks demonstrated skills independently of competitive rounds. */
public final class TutorialProgress {
    public enum Step {
        MOVE, SWITCH, SELECT, FEED, SPRINT, COLLECT, RESUPPLY, COMPLETE
    }

    private Step step = Step.MOVE;
    private float distance;
    private boolean previousDemonstrated;
    private boolean nextDemonstrated;

    public void observeSwitch(boolean previous, boolean next) {
        if (step != Step.SWITCH) return;
        previousDemonstrated |= previous;
        nextDemonstrated |= next;
        if (previousDemonstrated && nextDemonstrated) {
            step = Step.SELECT;
        }
    }

    public boolean previousDemonstrated() {
        return previousDemonstrated;
    }

    public boolean nextDemonstrated() {
        return nextDemonstrated;
    }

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
                if (distance >= 64f) step = Step.SWITCH;
            }
            case SWITCH -> {}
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
            case SWITCH -> "Press Q and E to switch between items.";
            case SELECT -> "Select Oats with 1 or click its slot.";
            case FEED -> "Use oats. Aim at the marked goose and click until it is full.";
            case SPRINT -> "Hold SHIFT while moving with WASD to sprint.";
            case COLLECT -> "Walk over the highlighted item to collect it.";
            case RESUPPLY -> "Follow the arrow to supplies. Stand nearby and hold R for 3 seconds.";
            case COMPLETE -> "Feed every wave before time runs out. Watch your composure!";
        };
    }
}
