package com.argentrose;

public record Quality(int quality) {
    private static final int MIN_QUALITY = 0;
    private static final int MAX_QUALITY = 50;

    public Quality increase(int delta) {
        return createQuality(quality + delta);
    }

    public Quality decrease(int delta) {
        return createQuality(quality - delta);
    }

    public Quality dropToZero() {
        return createQuality(MIN_QUALITY);
    }

    private static Quality createQuality(int newQuality) {
        return new Quality(Math.clamp(newQuality, MIN_QUALITY, MAX_QUALITY));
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
}
