import java.time.LocalDate;

/**
 * A friend in the social/relationship manager system.
 *
 * Inherits all Person fields and adds:
 * - closeness rating (1–10)
 */
public class Friend implements Person {

    private final String name;
    private int age;
    private final java.time.LocalDate birthday;
    private LocalDate lastMeetup;
    private LocalDate lastContact;

    // Bonus feature TODO
    private int closeness; // 1–10

    /**
     * Create a new Friend.
     *
     * @param name friend's name
     * @param age friend's age
     * @param birthday their birthday
     * @param closeness closeness rating (1–10)
     */
    public Friend(String name, int age, java.time.LocalDate birthday, int closeness,
                  LocalDate lastMeetup, LocalDate lastContact) {
        this.name = name;
        this.age = age;
        this.birthday = birthday;
        this.lastMeetup = lastMeetup;
        this.lastContact= lastContact;
        this.closeness = Math.max(1, Math.min(closeness, 10)); // clamp
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getAge() {
        return age;
    }

    @Override
    public LocalDate getBirthday() {
        return birthday;
    }

    @Override
    public LocalDate getLastMeetup() {
//        TODO
        return lastMeetup;
    }

    @Override
    public LocalDate getLastContact() {
//        TODO
        return lastContact;
    }

    @Override
    public void setLastMeetup(int days) {
        return;
//        TODO
    }

    @Override
//    TODO
    public void setLastContact(int days) {
//        this.lastContact = Math.max(0, days);
    }

    /**
     * @return how close this friend is (1–10)
     */
    public int getCloseness() {
        return closeness;
    }

    /**
     * Update closeness rating.
     * @param closeness rating from 1 to 10
     */
    public void setCloseness(int closeness) {
        this.closeness = Math.max(1, Math.min(closeness, 10));
    }

    @Override
    public String toString() {
        return "Friend{name='" + name + "', age=" + age +
                ", closeness=" + closeness +
                ", lastMeetup=" + lastMeetup +
                ", lastContact=" + lastContact + "}";
    }
}

