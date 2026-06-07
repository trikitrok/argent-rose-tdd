package com.argentrose;

import java.util.Objects;

public final class Quality {
    private static final int MIN_QUALITY = 0;
    private static final int MAX_QUALITY = 50;
    private final int quality;

    public Quality(int quality) {
        this.quality = quality;
    }

    public Quality increase(int delta) {
        return createQuality(quality + delta);
    }

    public Quality decrease(int delta) {
        return createQuality(quality - delta);
    }

    public Quality dropToZero() {
        return createQuality(MIN_QUALITY);
    }

    @Override
    public int hashCode() {
        return Objects.hash(quality);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (Quality) obj;
        return this.quality == that.quality;
    }

    @Override
    public String toString() {
        return "Quality[quality=%d]".formatted(quality);
    }

    private static Quality createQuality(int newQuality) {
        return new Quality(Math.clamp(newQuality, MIN_QUALITY, MAX_QUALITY));
    }
}
