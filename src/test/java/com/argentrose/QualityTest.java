package com.argentrose;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class QualityTest {
    
    @Test
    void equality() {
        assertThat(quality(25)).isNotEqualTo(quality(0));
    }
    
    private Quality quality(int quality) {
        return new Quality(quality);
    }
}
