package com.termux.x11.input;

/** Matches a second touch-down to the last completed left tap. */
final class TapPairDetector {
    private long lastTime = -1;
    private float x;
    private float y;

    void recordTap(long time, float x, float y) {
        this.lastTime = time;
        this.x = x;
        this.y = y;
    }

    boolean takeSecondTap(long time, float x, float y, boolean trackpad, long timeout, int slop) {
        long elapsed = time - lastTime;
        float dx = x - this.x;
        float dy = y - this.y;
        boolean matches = lastTime >= 0 && elapsed >= 0 && elapsed <= timeout
                && (trackpad || dx * dx + dy * dy <= (float) slop * slop);
        clear();
        return matches;
    }

    static boolean movedBeyondSlop(float startX, float startY, float x, float y, int slop) {
        float dx = x - startX;
        float dy = y - startY;
        return dx * dx + dy * dy > (float) slop * slop;
    }

    void clear() {
        lastTime = -1;
    }

    float lastX() {
        return x;
    }

    float lastY() {
        return y;
    }
}
