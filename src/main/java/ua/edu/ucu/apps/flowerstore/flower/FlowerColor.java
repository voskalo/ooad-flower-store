package ua.edu.ucu.apps.flowerstore.flower;

/**
 * Flower colours. Each colour carries its hex code, and {@link #toString()} returns it.
 * An enum allows only the colours listed here, so a typo such as "Reed" cannot be stored.
 */
public enum FlowerColor {
    RED("#FF0000"),
    BLUE("#0000FF"),
    WHITE("#FFFFFF"),
    YELLOW("#FFFF00");

    private final String hexCode;

    FlowerColor(String hexCode) {
        this.hexCode = hexCode;
    }

    @Override
    public String toString() {
        return hexCode;
    }
}
