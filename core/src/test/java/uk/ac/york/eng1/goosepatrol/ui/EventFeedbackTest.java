package uk.ac.york.eng1.goosepatrol.ui;

import org.junit.jupiter.api.Test;
import uk.ac.york.eng1.goosepatrol.hidden_event.AdventureEvent.Type;

import static org.junit.jupiter.api.Assertions.*;

class EventFeedbackTest {

    @Test void noEventFeedbackBeforeDiscovery() {
        var f=new EventFeedback();
        assertFalse(f.hasNotice());
        assertNull(f.currentNotice());
        assertEquals(0,f.activeBursts());
    }

    @Test void allFiveEventsHaveDistinctNotices() {
        var f=new EventFeedback();
        for(var type:Type.values())
            f.add(type,100,100,10);

        for(var type:Type.values()) {
            assertEquals(type,f.currentNotice().type());
            assertFalse(f.currentNotice().title().isBlank());
            assertFalse(f.currentNotice().detail().isBlank());
            f.update(3f);
        }
        assertFalse(f.hasNotice());
    }

    @Test void simultaneousDiscoveriesAreNotLost() {
        var f=new EventFeedback();
        f.add(Type.RAIN,100,100,0);
        f.add(Type.SECRET_DUCK,200,200,0);

        assertEquals(Type.RAIN,f.currentNotice().type());
        f.update(3f);
        assertEquals(Type.SECRET_DUCK,f.currentNotice().type());
        f.update(3f);
        assertFalse(f.hasNotice());
    }

    @Test void worldBurstExpiresBeforeNotice() {
        var f=new EventFeedback();
        f.add(Type.BACKPACK,100,100,0);

        f.update(2f);
        assertEquals(0,f.activeBursts());
        assertTrue(f.hasNotice());

        f.update(1f);
        assertFalse(f.hasNotice());
    }

    @Test void calmNoticeReportsActualRecovery() {
        var f=new EventFeedback();
        f.add(Type.RELAXATION_BREAK,0,0,7);
        assertEquals("+7 CALM",f.currentNotice().detail());
    }

    @Test void fullCalmDoesNotClaimTwentyFiveRecovery() {
        var f=new EventFeedback();
        f.add(Type.RELAXATION_BREAK,0,0,0);
        assertEquals("+0 CALM",f.currentNotice().detail());
    }

    @Test void freshDiscoveryGetsFullNoticeDuration() {
        var f=new EventFeedback();
        f.add(Type.RAIN,0,0,0);
        f.update(20f);

        f.add(Type.BACKPACK,0,0,0);
        f.update(2.9f);
        assertTrue(f.hasNotice());
        f.update(0.2f);
        assertFalse(f.hasNotice());
    }

    @Test void invalidTimeIsRejected() {
        var f=new EventFeedback();
        assertThrows(IllegalArgumentException.class,
                ()->f.update(-1f));
        assertThrows(IllegalArgumentException.class,
                ()->f.update(Float.NaN));
    }
}
