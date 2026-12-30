package com.jsibbold.zoomage;

import org.junit.Test;
import static org.junit.Assert.*;

public class PanBoundaryTest {
    @Test public void outwardAtEachEdge() {
        assertTrue(PanBoundary.outward(5, 0, -0.1f, -20, 200, 180, 100, 100));
        assertTrue(PanBoundary.outward(-5, 0, -100, -20, 100, 180, 100, 100));
        assertTrue(PanBoundary.outward(0, 5, -20, 0, 180, 200, 100, 100));
        assertTrue(PanBoundary.outward(0, -5, -20, -100, 180, 100, 100, 100));
    }

    @Test public void keepInwardParallelAndStationaryDrags() {
        assertFalse(PanBoundary.outward(-4, 1, 0, -20, 200, 180, 100, 100));
        assertFalse(PanBoundary.outward(1, 4, 0, -20, 200, 180, 100, 100));
        assertFalse(PanBoundary.outward(0, 0, 0, 0, 100, 100, 100, 100));
    }
}
