package uk.ac.york.eng1.goosepatrol.core;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TutorialProgressTest {
    @Test void startsWithMovement() {
        assertEquals(TutorialProgress.Step.MOVE,
                new TutorialProgress().getStep());
    }

    @Test void stationaryPlayerCannotAdvance() {
        var t = new TutorialProgress();
        t.observe(0,true,true,true);
        assertEquals(TutorialProgress.Step.MOVE,t.getStep());
    }

    @Test void skillsAdvanceInOrder() {
        var t = new TutorialProgress();
        t.observe(64,false,false,false);
        assertEquals(TutorialProgress.Step.SELECT,t.getStep());
        t.observe(0,true,false,false);
        assertEquals(TutorialProgress.Step.FEED,t.getStep());
        t.observe(0,false,true,false);
        assertEquals(TutorialProgress.Step.SPRINT,t.getStep());
        t.observe(64,false,false,false);
        assertEquals(TutorialProgress.Step.SPRINT,t.getStep());
        t.observe(64,false,false,true);
        assertEquals(TutorialProgress.Step.COMPLETE,t.getStep());
    }

    @Test void movementAccumulates() {
        var t = new TutorialProgress();
        t.observe(32,false,false,false);
        t.observe(32,false,false,false);
        assertEquals(TutorialProgress.Step.SELECT,t.getStep());
    }
}
