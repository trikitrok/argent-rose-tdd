package com.argentrose;

import com.argentrose.quality_update_policies.RegularProductQualityUpdatePolicy;
import com.argentrose.quality_update_policies.TheatrePassesQualityUpdatePolicy;

class QualityUpdatePolicyFactory {
    static QualityUpdatePolicy createQualityUpdatePolicy(String description) {
        if ("Theatre Passes".equalsIgnoreCase(description)) {
            return new TheatrePassesQualityUpdatePolicy();
        }
        return new RegularProductQualityUpdatePolicy();
    }
}
