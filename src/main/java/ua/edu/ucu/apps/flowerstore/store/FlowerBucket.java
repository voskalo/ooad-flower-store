package ua.edu.ucu.apps.flowerstore.store;

import java.util.ArrayList;
import java.util.List;

/**
 * A bucket of packs. getPrice() asks each pack for its own price (pack.getPrice()),
 * instead of reaching through the pack to its flower (Law of Demeter).
 */
public class FlowerBucket implements Item {
    private final List<FlowerPack> packs = new ArrayList<>();

    public void add(FlowerPack pack) {
        packs.add(pack);
    }

    /** Returns an unmodifiable view, so the bucket can only be changed through {@link #add}. */
    public List<FlowerPack> getPacks() {
        return List.copyOf(packs);
    }

    @Override
    public double getPrice() {
        double total = 0;
        for (FlowerPack pack : packs) {
            total += pack.getPrice();
        }
        return total;
    }

    @Override
    public String getDescription() {
        return "Flower bucket";
    }
}
