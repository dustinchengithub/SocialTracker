import java.util.Set;

public class Restaurant implements Location {
    private final Set<Suitability> suitableFor;
    private final PriceRange priceRange;
    private final String relativeAddress;
    private final String exactAddress;

    /**
     * Cuisine (Chinese, French, etc. Keep in mind larger categories like Asian include Chinese)
     */
    private final String cuisine;

    public Restaurant(Set<Suitability> suitableFor, PriceRange priceRange, String relativeAddress, String exactAddress, String cuisine) {
        this.suitableFor = suitableFor;
        this.priceRange = priceRange;
        this.relativeAddress = relativeAddress;
        this.exactAddress = exactAddress;
        this.cuisine = cuisine;
    }

    @Override
    public Set<Suitability> getSuitableFor() {
        return suitableFor;
    }

    @Override
    public PriceRange getPriceRange() {
        return priceRange;
    }

    @Override
    public String getRelativeAddress() {
        return relativeAddress;
    }

    @Override
    public String getExactAddress() {
        return exactAddress;
    }

    public String getCuisine() {
        return cuisine;
    }
}