package ua.edu.ucu.apps.flowerstore.store;

import java.util.ArrayList;
import java.util.List;
import ua.edu.ucu.apps.flowerstore.flower.Flower;

/** The shop's stock. The store keeps its own copies, so later changes to a flower do not affect it. */
public class Store {
    private final List<Flower> flowers = new ArrayList<>();

    public void add(Flower flower) {
        flowers.add(new Flower(flower));
    }

    /** Returns copies of the flowers that match the specification. */
    public List<Flower> search(FlowerSpec spec) {
        return flowers.stream()
                .filter(spec::matches)
                .map(Flower::new)
                .toList();
    }
}
