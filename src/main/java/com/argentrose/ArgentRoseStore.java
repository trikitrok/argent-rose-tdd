package com.argentrose;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.StringJoiner;

public class ArgentRoseStore {

    private final List<Product> inventory;

    public ArgentRoseStore(List<Product> inventory) {
        this.inventory = new ArrayList<>(inventory);
    }

    public void update() {
        for (Product product : inventory) {
            product.update();
        }
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(inventory);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ArgentRoseStore that = (ArgentRoseStore) o;
        return Objects.equals(inventory, that.inventory);
    }

    @Override
    public String toString() {
        return new StringJoiner(", \n",
                                ArgentRoseStore.class.getSimpleName() + "[", "]")
                .add("inventory=" + inventory)
                .toString();
    }

}
