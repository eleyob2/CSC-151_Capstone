/**
 * Represents an object that can write its data through {@link SaveDataManager}.
 * @author Elnatan Teaghes
 */

/* * Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. */

public interface Saveable {
    /** Saves the object's current data to the application's local save files. */
    void save();
}
