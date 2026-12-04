package ua.edu.ucu.apps.flowerstore.store;

import ua.edu.ucu.apps.flowerstore.flower.Flower;

/** Several flowers of one kind. The pack keeps its own copy of the flower. */
public class FlowerPack {
    private final Flower flower;
    private final int quantity;

    public FlowerPack(Flower flower, int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("quantity must not be negative: " + quantity);
        }
        this.flower = new Flower(flower);
        this.quantity = quantity;
    }

    /** Returns a copy, so changing it does not change the price of this pack. */
    public Flower getFlower() {
        return new Flower(flower);
    }

    public int getQuantity() {
        return quantity;
    }

    /** The price of the whole pack: the price of one flower times the quantity. */
    public double getPrice() {
        return flower.getPrice() * quantity;
    }
}
