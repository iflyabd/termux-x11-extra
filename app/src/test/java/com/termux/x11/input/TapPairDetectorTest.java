package com.termux.x11.input;

import org.junit.Test;

import static org.junit.Assert.*;

public class TapPairDetectorTest {
    private final TapPairDetector detector = new TapPairDetector();

    @Test public void secondTapCanStartDragAndIsConsumedOnce() {
        detector.recordTap(100, 20, 30);
        assertTrue(detector.takeSecondTap(220, 22, 31, false, 300, 8));
        assertEquals(20f, detector.lastX(), 0f);
        assertEquals(30f, detector.lastY(), 0f);
        assertFalse(detector.takeSecondTap(250, 22, 31, false, 300, 8));
    }

    @Test public void touchscreenRejectsDistantOrLateTaps() {
        detector.recordTap(100, 20, 30);
        assertFalse(detector.takeSecondTap(200, 40, 30, false, 300, 8));
        detector.recordTap(100, 20, 30);
        assertFalse(detector.takeSecondTap(401, 20, 30, false, 300, 8));
    }

    @Test public void trackpadUsesPointerPositionEvenWhenFingerLandsElsewhere() {
        detector.recordTap(100, 20, 30);
        assertTrue(detector.takeSecondTap(200, 200, 300, true, 300, 8));
    }

    @Test public void movementOrHoldCancelsPendingPair() {
        detector.recordTap(100, 20, 30);
        detector.clear();
        assertFalse(detector.takeSecondTap(200, 20, 30, true, 300, 8));
    }

    @Test public void secondTouchMustMoveBeyondSlopToStartDragging() {
        assertFalse(TapPairDetector.movedBeyondSlop(10, 10, 13, 14, 5));
        assertTrue(TapPairDetector.movedBeyondSlop(10, 10, 16, 10, 5));
        assertTrue(TapPairDetector.movedBeyondSlop(10, 10, 10, 4, 5));
    }

    @Test public void rejectsMissingOrOutOfOrderEvents() {
        assertFalse(detector.takeSecondTap(0, 0, 0, true, 300, 8));
        detector.recordTap(100, 20, 30);
        assertFalse(detector.takeSecondTap(99, 20, 30, true, 300, 8));
    }
}
