package uk.ac.york.eng1.goosepatrol.item;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TargetedFoodCoverageTest {

    @Test
    void selectsNearestHungryTargetsWithinRange() {
        TargetedFood food=new TargetedFood("Test",3,100,2){};

        Feedable near=mock(Feedable.class);
        Feedable boundary=mock(Feedable.class);
        Feedable far=mock(Feedable.class);
        Feedable full=mock(Feedable.class);

        when(near.isHungry()).thenReturn(true);
        when(near.getX()).thenReturn(20f);

        when(boundary.isHungry()).thenReturn(true);
        when(boundary.getX()).thenReturn(100f);

        when(far.isHungry()).thenReturn(true);
        when(far.getX()).thenReturn(101f);

        assertEquals(100f,food.getRange());
        assertEquals(2,food.getMaxTargets());

        assertTrue(food.apply(0,0,
            List.of(far,boundary,full,near)));

        verify(near).feed();
        verify(boundary).feed();
        verify(far,never()).feed();
        verify(full,never()).feed();

        assertFalse(food.apply(0,0,List.of(far,full)));

        assertThrows(IllegalArgumentException.class,
            () -> new TargetedFood("Test",1,-1,1){});
        assertThrows(IllegalArgumentException.class,
            () -> new TargetedFood("Test",1,100,11){});
    }
}
