public interface Saveable {
    void save();

    public default void saveID() {
        // Default implementation
    }

    public default void saveDate() {
        // Default implementation
    }

    public default void saveName() {
        // Default implementation
    }

    public default void saveWeight() {
        // Default implementation
    }

    public default void saveHeight() {
        // Default implementation
    }

    public default void saveExerciseType(){
        // Default implementation
    }
    
    public default void saveDifficulty(){
        // Default implementation
    }
}

