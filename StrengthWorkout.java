/* Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. */

import java.util.GregorianCalendar;

/**
 * A strength workout that tracks repetitions, sets, and lifted weight.
 * @author Rafal Toborek
 */
public class StrengthWorkout extends Workout {
    private String id;
    private String exerciseType;
    private int difficulty;
    private GregorianCalendar date;
    private int reps; 
    private int sets; 
    private int weight; 

    /**
     * Creates a strength workout with its exercise measurements.
     * @param exerciseType exercise name
     * @param difficulty perceived difficulty from 1 to 5
     * @param date workout date and time
     * @param reps number of repetitions
     * @param sets number of sets
     * @param weight weight used
     */
    public StrengthWorkout(String exerciseType, int difficulty, GregorianCalendar date,
                          int reps, int sets, int weight) {
        super(exerciseType, difficulty, date);
        this.reps = reps;
        this.sets = sets;
        this.weight = weight;
    }

    /** @return repetition count */
    public int getReps() { return reps; }
    /** @param reps new repetition count */
    public void setReps(int reps) { this.reps = reps; }
    /** @return set count */
    public int getSets() { return sets; }
    /** @param sets new set count */
    public void setSets(int sets) { this.sets = sets; }
    /** @return weight used */
    public int getWeight() { return weight; }
    /** @param weight new weight value */
    public void setWeight(int weight) { this.weight = weight; }

    /** @return strength type label saved with this workout */
    @Override
    protected String getWorkoutType() { return "Strength"; }

    /** @return the strength-specific values to save */
    @Override
    protected Object[] getWorkoutDetails() {
        return new Object[] { reps, sets, weight };
    }

    /**    (non-Javadoc)
     * StrengthWorkout save interface implementation
     * @see Workout#save()
     */
    @Override
    public void save() {
        Object[] savedObject = new Object[] { id, exerciseType, difficulty, date, "Strength", reps, sets, weight };
        SaveDataManager.saveDataReceiveWorkout(savedObject, this.id);
    }
}
