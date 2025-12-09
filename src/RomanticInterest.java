import java.time.LocalDate;

/**
 * A romantic interest in the social/relationship manager system.
 *
 * Inherits all Person fields and Friend fields and adds:
 * - Pursuing ("Actively", "Inactive but open" (in the future), "Friend", "Not in my life")
 * - TypeInterest ("Long term, casual, fwb, hookup)
 */

public class RomanticInterest extends Friend {

    public enum Pursuing {
        ACTIVE,
        FRIEND,
        INACTIVE,
        NOTINLIFE
    }
    public enum TypeInterest{
        LONGTERM,
        CASUAL,
        FWB,
        HOOKUP
    }

    private Pursuing pursuing;
    private TypeInterest typeInterest;

    /**
     * Create a new Romantic Interest. Use Friend constructor and also
     *
     * @param pursuing Pursuing status
     * @param typeInterest Type of interest/relationship
     */
    public RomanticInterest(String name, int age, java.time.LocalDate birthday, int closeness, LocalDate lastMeetup,
                            LocalDate lastContact, Pursuing pursuing, TypeInterest typeInterest) {
        super(name, age, birthday, closeness, lastMeetup, lastContact);
        this.pursuing = pursuing;
        this.typeInterest = typeInterest;
    }

    /**
     * @return Pursuing status
     */
    public Pursuing getPursuing() {
        return pursuing;
    }

    /**
     * @return Interest status
     */
    public TypeInterest getTypeInterest() {
        return typeInterest;
    }
}
