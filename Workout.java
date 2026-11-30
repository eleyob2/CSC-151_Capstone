import java.util.GregorianCalendar;

public abstract class Workout implements Saveable{
    private String exerciseType;
    private int difficulty;
    private GregorianCalendar date;

    protected Workout(String exerciseType, int difficulty, GregorianCalendar date) {
        this.exerciseType = exerciseType;
        this.difficulty = difficulty;
        this.date = date;
    }

    @Override 
    public String toString() {
        return "Workout: " + this.exerciseType + ", Difficulty: " + this.difficulty + ", Date: " + this.date.getTime();
    }

    public String getExerciseType() {
        return exerciseType;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public GregorianCalendar getDate() {
        return date;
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
}
