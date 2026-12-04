/* Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. */

// Author: Rafal Toborek
// Date 12/1/2026

import java.util.GregorianCalendar;

/**
 * Represents a workout that tracks repetitions, sets, and weight.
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
     * Creates a strength workout with its exercise and workout details.
     * @param exerciseType the type of exercise
     * @param difficulty the difficulty of the workout
     * @param date the date of the workout
     * @param reps the number of repetitions performed
     * @param sets the number of sets performed
     * @param weight the weight used for the exercise
     */
    public StrengthWorkout(String exerciseType, int difficulty, GregorianCalendar date, int reps, int sets, int weight) {
        super(exerciseType, difficulty, date);
        this.reps = reps;
        this.sets = sets;
        this.weight = weight;
    }


    /**
     * returns the number of reps
     * @return reps
     */
    public int getReps() {
        return reps;
    }
    
    /**
     * sets the number of reps
     * @param reps the number of reps to set
     */
    public void setReps(int reps) {
        this.reps = reps;
    }

    /**
     * returns the number of sets
     * @return sets
     */
    public int getSets() {
        return sets;
    }

    /**
     * sets the number of sets
     * @param sets the number of sets to set
     */
    public void setSets(int sets) {
        this.sets = sets;
    }

    /**
     * returns the weight
     * @return weight
     */
    public int getWeight() {
        return weight;
    }

    /**
     * sets the weight
     * @param weight the weight to set
     */
    public void setWeight(int weight) {
        this.weight = weight;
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
