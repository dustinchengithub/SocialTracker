import java.util.Set;

public class Activity implements Location {
    public enum Category {
        SPORTS,
        HIKING,
        SCENIC,
        OTHER
    }

    private final Set<Suitability> suitableFor;
    private PriceRange priceRange;
    private String relativeAddress;
    private String exactAddress;
    private final Category category;

    public Activity(Set<Suitability> suitableFor, PriceRange priceRange, String relativeAddress, String exactAddress, Category category) {
        this.suitableFor = suitableFor;
        this.priceRange = priceRange;
        this.relativeAddress = relativeAddress;
        this.exactAddress = exactAddress;
        this.category = category;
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

    public Category getCategory() {
        return category;
    }
}