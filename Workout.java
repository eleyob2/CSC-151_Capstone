import java.util.GregorianCalendar;
import java.util.Base64;
import java.security.SecureRandom;

public abstract class Workout implements Saveable {
    private static String id;
    private String exerciseType;
    private int difficulty;
    private GregorianCalendar date;

    protected Workout(String exerciseType, int difficulty, GregorianCalendar date) {
        this.exerciseType = exerciseType;
        this.difficulty = difficulty;
        this.date = date;
        this.id = generateID();
    }

    @Override 
    public String toString() {
        return "Workout: " + this.exerciseType + ", Difficulty: " + this.difficulty + ", Date: " + this.date.getTime();
    }

    static String generateID() {
        byte[] idBytes = new byte[12];
        new SecureRandom().nextBytes(idBytes);
        String newID = Base64.getUrlEncoder().withoutPadding().encodeToString(idBytes).substring(0, 15);
        System.out.println("DEBUG: new id = " + newID);
        return newID;
    }

    public String getID() {
        return this.id;
    }

    public String getExerciseType() {
        return this.exerciseType;
    }

    public int getDifficulty() {
        return this.difficulty;
    }

    public GregorianCalendar getDate() {
        return this.date;
    }

    /**
     * Do not use unless restoring previous save data.
     */
    public void setID(String id) {
        this.id = id;
    }

    public void setExerciseType(String exerciseType) {
        this.exerciseType = exerciseType;
    }

    public void setDifficulty(int difficulty) {
        this.difficulty = difficulty;
    }

    public void setDate(GregorianCalendar date) {
        this.date = date;
    }

    /*
     * Workout saveable interface methods implementation.
    */

    @Override
    public void save() {
        Object[] savedObject = new Object[] { id, exerciseType, difficulty, date };
        SaveDataManager.saveDataReceive(savedObject);
    }
}
