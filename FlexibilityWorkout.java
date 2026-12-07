/* Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. */

// Author: Elnatan Eyob Teaghes
// Date 12/07/2026

import java.util.GregorianCalendar;

/**
 * A flexibility workout that records duration.
 * @author Elnatan Eyob Teaghes
 */
public class FlexibilityWorkout extends Workout {
    private int duration;
    private int numberofStretches;


    /**
     * Creates a flexibility workout with its exercise and flexibility measurements.
     * @param exerciseType flexibility exercise name
     * @param difficulty perceived difficulty from 1 to 5
     * @param date workout date and time
     * @param duration duration of the workout
     * @param numberofStretches number of stretches performed
     */
    public FlexibilityWorkout(String exerciseType, int difficulty, GregorianCalendar date, int duration, int numberofStretches) {
        super(exerciseType, difficulty, date);
        this.duration = duration;
        this.numberofStretches = numberofStretches;
    }
    /** @return the duration of the workout */
    public int getDuration() {return duration;}
    /** @param duration new duration value */
    public void setDuration(int duration) {this.duration = duration;}

    /** @return flexibility type label saved with this workout */
    @Override
    protected String getWorkoutType() {return "Flexibility";}

    /** @return the flexibility-specific values to save */
    @Override
    protected Object[] getWorkoutDetails() {
        return new Object[] {duration, numberofStretches};
    }


}
