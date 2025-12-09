import java.util.Set;

public interface Location {
    enum Suitability {
        ONE_FRIEND,
        MULT_FRIENDS,
        DATE
    }

    enum PriceRange {
        $,          // Less than $10
        $$,         // $11 - 31
        $$$,        // $31 - 60
        $$$$        // More than $60
    }

    Set<Suitability> getSuitableFor(); // Set so you can assign multiple values

    PriceRange getPriceRange();

    /**
     * Relative Address description: Neighborhood if in NorCal, city if in USA but outside the bay,
     *                       city and country if international.
     */
    String getRelativeAddress();

    String getExactAddress();
}