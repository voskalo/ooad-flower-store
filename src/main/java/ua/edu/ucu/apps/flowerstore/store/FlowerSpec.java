package ua.edu.ucu.apps.flowerstore.store;

import ua.edu.ucu.apps.flowerstore.flower.Flower;
import ua.edu.ucu.apps.flowerstore.flower.FlowerColor;
import ua.edu.ucu.apps.flowerstore.flower.FlowerType;

/** What a customer is looking for. A null field means "any". */
public record FlowerSpec(FlowerType type, FlowerColor color, Double maxPrice) {

    /** True if the flower satisfies every field that is not null. */
    public boolean matches(Flower flower) {
        if (type != null && flower.getFlowerType() != type) {
            return false;
        }
        // The flower exposes its colour as the hex code, which is the same text as FlowerColor.toString().
        if (color != null && !color.toString().equals(flower.getColor())) {
            return false;
        }
        return maxPrice == null || flower.getPrice() <= maxPrice;
    }
}
