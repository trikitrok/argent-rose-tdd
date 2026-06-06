package com.argentrose.quality_update_policies;

import com.argentrose.Quality;
import com.argentrose.QualityUpdatePolicy;

public class TheatrePassesQualityUpdatePolicy implements QualityUpdatePolicy {

    @Override
    public Quality update(Quality quality, int sellIn) {
        if (sellIn < 0) {
            return quality.dropToZero();
        } else if (sellIn <= 5) {
            return quality.increase(3);
        } else {
            return quality.increase(1);
        }
    }
}
