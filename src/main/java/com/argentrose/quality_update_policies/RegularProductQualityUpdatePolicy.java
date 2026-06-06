package com.argentrose.quality_update_policies;

import com.argentrose.Quality;
import com.argentrose.QualityUpdatePolicy;

public class RegularProductQualityUpdatePolicy implements QualityUpdatePolicy {
    @Override
    public Quality update(Quality quality, int sellIn) {
        int changeBeforeExpiry = 2;
        int decrease = (sellIn <= -1) ? changeBeforeExpiry * 2 : changeBeforeExpiry;
        return quality.decrease(decrease);
    }
}
