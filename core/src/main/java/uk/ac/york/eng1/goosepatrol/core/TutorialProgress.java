package uk.ac.york.eng1.goosepatrol.core;

/** Tracks demonstrated skills independently of competitive rounds. */
public final class TutorialProgress {
    public enum Step {
        MOVE, SELECT, FEED, SPRINT, COMPLETE
    }

    private Step step = Step.MOVE;
    private float distance;

    public Step getStep() { return step; }

    public void observe(float moved, boolean selected,
                        boolean fed, boolean sprinted) {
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
                if (distance >= 64f) step = Step.COMPLETE;
            }
            case COMPLETE -> {}
        }
    }

    public String instruction() {
        return switch (step) {
            case MOVE -> "Move around using WASD or the arrow keys.";
            case SELECT -> "Select another item using Q, E or number keys.";
            case FEED -> "Select oats or bread. Aim at the goose and click.";
            case SPRINT -> "Hold SHIFT and move to sprint.";
            case COMPLETE -> "You are ready for your first patrol!";
        };
    }
}
