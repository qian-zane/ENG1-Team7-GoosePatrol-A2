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
        assertEquals(TutorialProgress.Step.SWITCH,t.getStep());
        t.observeSwitch(true,true);
        assertEquals(TutorialProgress.Step.SELECT,t.getStep());
        t.observe(0,true,false,false);
        assertEquals(TutorialProgress.Step.FEED,t.getStep());
        t.observe(0,false,true,false);
        assertEquals(TutorialProgress.Step.SPRINT,t.getStep());
        t.observe(64,false,false,false);
        assertEquals(TutorialProgress.Step.SPRINT,t.getStep());
        t.observe(64,false,false,true);
        assertEquals(TutorialProgress.Step.COLLECT,t.getStep());
        t.observe(0,false,false,false,true,false);
        assertEquals(TutorialProgress.Step.RESUPPLY,t.getStep());
        t.observe(0,false,false,false,false,true);
        assertEquals(TutorialProgress.Step.COMPLETE,t.getStep());
    }

    @Test void movementAccumulates() {
        var t = new TutorialProgress();
        t.observe(32,false,false,false);
        t.observe(32,false,false,false);
        assertEquals(TutorialProgress.Step.SWITCH,t.getStep());
        t.observeSwitch(true,true);
        assertEquals(TutorialProgress.Step.SELECT,t.getStep());
    }

    @Test void instructionsMatchEachSkill() {
        var t=new TutorialProgress();
        assertTrue(t.instruction().contains("WASD"));
        t.observe(64,false,false,false);
        assertTrue(t.instruction().contains("Q and E"));
        t.observeSwitch(true,true);
        assertTrue(t.instruction().contains("Select"));
        t.observe(0,true,false,false);
        assertTrue(t.instruction().contains("oats"));
        t.observe(0,false,true,false);
        assertTrue(t.instruction().contains("SHIFT"));
        t.observe(64,false,false,true);
        assertTrue(t.instruction().contains("collect"));
        t.observe(0,false,false,false,true,false);
        assertTrue(t.instruction().contains("hold R"));
        t.observe(0,false,false,false,false,true);
        assertTrue(t.instruction().contains("composure"));
        t.observe(100,true,true,true);
        assertEquals(TutorialProgress.Step.COMPLETE,t.getStep());
    }

    @Test void negativeMovementDoesNotUndoProgress() {
        var t=new TutorialProgress();
        t.observe(32,false,false,false);
        t.observe(-100,false,false,false);
        t.observe(32,false,false,false);
        assertEquals(TutorialProgress.Step.SWITCH,t.getStep());
        t.observeSwitch(true,true);
        assertEquals(TutorialProgress.Step.SELECT,t.getStep());
    }


    @Test void feedingOnlyAllowedDuringFeedingStep() {
        var t = new TutorialProgress();
        assertFalse(t.allowsFeeding());
        t.observe(64,false,true,false);
        assertFalse(t.allowsFeeding());
        t.observeSwitch(true,true);
        t.observe(0,true,false,false);
        assertTrue(t.allowsFeeding());
        t.observe(0,false,true,false);
        assertFalse(t.allowsFeeding());
    }

    @Test void earlyPickupAndSupplyDoNotSkipSteps() {
        var t = new TutorialProgress();
        t.observe(64,true,true,true,true,true);
        assertEquals(TutorialProgress.Step.SWITCH,t.getStep());
        t.observeSwitch(true,true);
        assertEquals(TutorialProgress.Step.SELECT,t.getStep());
        t.observe(0,true,false,false,true,true);
        t.observe(0,false,true,false,true,true);
        t.observe(64,false,false,true,true,true);
        assertEquals(TutorialProgress.Step.COLLECT,t.getStep());
        t.observe(0,false,false,false,false,true);
        assertEquals(TutorialProgress.Step.COLLECT,t.getStep());
        t.observe(0,false,false,false,true,false);
        assertEquals(TutorialProgress.Step.RESUPPLY,t.getStep());
        t.observe(0,false,false,false,false,true);
        assertEquals(TutorialProgress.Step.COMPLETE,t.getStep());
    }

    @Test void switchingRequiresBothDirections() {
        var t = new TutorialProgress();
        t.observeSwitch(true,true);
        assertEquals(TutorialProgress.Step.MOVE,t.getStep());

        t.observe(64,false,false,false);
        t.observeSwitch(true,false);
        assertEquals(TutorialProgress.Step.SWITCH,t.getStep());
        t.observeSwitch(true,false);
        assertEquals(TutorialProgress.Step.SWITCH,t.getStep());
        t.observeSwitch(false,true);
        assertEquals(TutorialProgress.Step.SELECT,t.getStep());
    }


    @Test
    void otherSkillsCannotSkipSwitchStage() {
        var t=new TutorialProgress();
        t.observe(64,false,false,false);
        t.observe(100,true,true,true,true,true);

        assertEquals(TutorialProgress.Step.SWITCH,t.getStep());
        assertFalse(t.previousDemonstrated());
        assertFalse(t.nextDemonstrated());

        t.observeSwitch(false,true);
        assertTrue(t.nextDemonstrated());
        assertFalse(t.previousDemonstrated());
        assertEquals(TutorialProgress.Step.SWITCH,t.getStep());
    }

}
