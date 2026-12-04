/**
 * Represents an object that can write its data through {@link SaveDataManager}.
 * @author AI
 */
public interface Saveable {
    /** Saves the object's current data to the application's local save files. */
    void save();
}
