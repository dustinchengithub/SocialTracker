import java.time.LocalDate;


/**
 * Social/relationship manager:
 * Manage friends, dates, how long it has been since I (met in person, texted)
 * - date/hangout ideas
 * - restaurants, activities, scenic spots
 *      - integrate Google Maps API?
 *
 * Classes:
 * - Person interface
 *      - Name, Age, How long it's been since we hung out, How long it's been since we talked/texted
 *      - Bonus features: birthday reminders
 *
 * - Friend(Person)
 *      - Bonus features: How close of a friend (1-10)
 *
 * - RomanticInterest(Friend)
 *      - Pursuing? ("Actively", "Inactive but open" (in the future), "Not in my life")
 *
 * - Location interface
 *      - SuitableFor: Friend, Friends, Date
 *      - PriceRange: $ - $$$$ (Under $10, 11-30, 31-60, >60)
 *      - RelativeAddress (Neighborhood if in NorCal, city if in USA but outside the bay,
 *                         city and country if international)
 *      - ExactAddress
 *      - Bonus feature: friend, how close is the barrier of entry? Friend ranking or date?
 *
 * - Restaurant(Location)
 *      - Cuisine (Chinese, French, etc. Keep in mind larger categories like Asian include Chinese)
 *
 * - Activity(Location)
 *      - Category: sports, hiking, scenic, other
 *
 *  Later: Maybe these things are more suitable for a persistent DB than an OOP language
 *         Cause then I have to load in all the locations and people for Java.
 *         Unless I have an initialization file? or something? I can figure it out
 *         as I go
 */


void main() {
    Friend breCao = new Friend("Bre Cao", 25, LocalDate.of(2000, 10, 1), 9,
                               LocalDate.of(2025, 11, 27),
                               LocalDate.of(2025, 11, 28));

    Friend akhilAerra = new Friend("Akhil Aerra", 26, LocalDate.of(1999, 1, 5),
                                   10, LocalDate.of(2025, 7, 5),
                                   LocalDate.of(2025, 11, 30));

    Friend dharmSodha = new Friend("Dharm Sodha", 26, LocalDate.of(1999, 3, 12),
                                   10, LocalDate.of(2025, 10, 19),
                                   LocalDate.of(2025, 10, 19));

    Friend sohamSaha = new Friend("Soham Saha", 25, LocalDate.of(1998, 12, 12),
                                  7, LocalDate.of(2025, 11, 23),
                                  LocalDate.of(2025, 11, 26));

    Friend willWang = new Friend("Will Wang", 25, LocalDate.of(1999, 4, 16),
                                 8, LocalDate.of(2025, 10, 19),
                                 LocalDate.of(2025, 12, 1));

    Friend arnoldHuang = new Friend("Arnold Huang", 25, LocalDate.of(1999, 11, 4),
            8, LocalDate.of(2025, 10, 19),
            LocalDate.of(2025, 12, 1));

    RomanticInterest dani = new RomanticInterest("Daniella",
                                                 26, LocalDate.of(1999, 11, 4),
                                                 6, LocalDate.of(2025, 11, 23),
                                                 LocalDate.of(2025, 12, 4),
                                                 RomanticInterest.Pursuing.ACTIVE,
                                                 RomanticInterest.TypeInterest.FWB);

}
