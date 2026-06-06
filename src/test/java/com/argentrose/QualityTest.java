package com.argentrose;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class QualityTest {

    public static final int MAX_QUALITY = 50;
    public static final int MI_QUALITY = 0;

    @Test
    void should_maintain_quality_within_bounds_when_increased() {
        Quality quality = quality(45);
        Quality increased = quality.increase(10);
        assertThat(increased).isEqualTo(quality(MAX_QUALITY));
    }

    @Test
    void should_maintain_quality_within_bounds_when_decreased() {
        Quality quality = quality(5);
        Quality decreased = quality.decrease(10);
        assertThat(decreased).isEqualTo(quality(MI_QUALITY));
    }

    @Test
    void should_drop_to_zero() {
        Quality quality = quality(25);
        assertThat(quality.dropToZero()).isEqualTo(quality(MI_QUALITY));
    }

    @ParameterizedTest
    @CsvSource({
            "10, 5, 15",
            "10, 50, 50",
            "0, 0, 0"
    })
    void increase_tests(int initial, int delta, int expected) {
        assertThat(quality(initial).increase(delta)).isEqualTo(quality(expected));
    }

    @ParameterizedTest
    @CsvSource({
            "10, 5, 5",
            "10, 15, 0",
            "50, 0, 50"
    })
    void decrease_tests(int initial, int delta, int expected) {
        assertThat(quality(initial).decrease(delta)).isEqualTo(quality(expected));
    }

    @Test
    void should_be_immutable() {
        Quality initial = quality(10);
        initial.increase(5);
        assertThat(initial).as("Quality should be immutable").isEqualTo(quality(10));
    }

    @Test
    void should_return_value() {
        Quality quality = quality(25);
        assertThat(quality.quality()).isEqualTo(25);
    }
    
    private Quality quality(int quality) {
        return new Quality(quality);
    }
}
