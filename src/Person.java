import java.time.LocalDate;

public interface Person {
    /**
     * @return the person's name
     */
    String getName();

    /**
     * @return the person's age
     */
    int getAge();

    /**
     * @return days since we met in person.
     */
    LocalDate getLastMeetup();

    /**
     * Update the days since last hangout.
     */
    void setLastMeetup(int days);

    /**
     * @return days since we talked/texted.
     */
    LocalDate getLastContact();

    /**
     * Update the days since last contact.
     */
    void setLastContact(int day);

    /**
     * Bonus feature: @return the person's birthday (for reminders)
     */
    LocalDate getBirthday();
}