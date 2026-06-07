package com.argentrose;

import java.util.Objects;
import java.util.StringJoiner;

public class Product {
    private final String description;
    private final QualityUpdatePolicy qualityUpdatePolicy;
    private Quality quality;
    private int sellIn;

    public Product(String description, int sellIn, int quality) {
        this.description = description;
        this.sellIn = sellIn;
        this.quality = new Quality(quality);
        this.qualityUpdatePolicy = QualityUpdatePolicyFactory.createQualityUpdatePolicy(description);
    }

    public void update() {
        decreaseSellIn();
        updateQuality();
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, quality, sellIn);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Product product)) return false;
        return sellIn == product.sellIn && Objects.equals(description, product.description) && Objects.equals(quality, product.quality);
    }

    @Override
    public String toString() {
        return new StringJoiner(", \n", Product.class.getSimpleName() + "[", "]")
                .add("description='" + description + "'")
                .add("quality=" + quality)
                .add("sellIn=" + sellIn)
                .toString();
    }

    private void updateQuality() {
        this.quality = qualityUpdatePolicy.update(quality, sellIn);
    }

    private void decreaseSellIn() {
        this.sellIn = this.sellIn - 1;
    }
}
