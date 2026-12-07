/* Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. */

// Author: Elnatan Teaghes
// Date 12/07/2026

import java.util.GregorianCalendar;


public class SportsWorkout extends Workout {
    private int duration;
    private int intensity;
    private int distance; //optional

    /**
     * Creates a sports workout with its exercise and sports measurements.
     * @param exerciseType sports exercise name
     * @param difficulty perceived difficulty from 1 to 5
     * @param date workout date and time
     * @param duration duration of the workout
     * @param intensity intensity of the workout
     * @param distance distance covered during the workout (optional)
     */
    public SportsWorkout(String exerciseType, int difficulty, GregorianCalendar date, int duration, int intensity, int distance) {
        super(exerciseType, difficulty, date);
        this.duration = duration;
        this.intensity = intensity;
        this.distance = distance;
    }

    /** @return the duration of the workout */
    public int getDuration() { return duration; }
    /** @param duration new duration value */
    public void setDuration(int duration) { this.duration = duration; }
    /** @return the intensity of the workout */
    public int getIntensity() { return intensity; }
    /** @param intensity new intensity value */
    public void setIntensity(int intensity) { this.intensity = intensity; }
    /** @return the distance covered during the workout */
    public int getDistance() { return distance; }
    /** @param distance new distance value */
    public void setDistance(int distance) { this.distance = distance; }

    /** @return sports type label saved with this workout */
    @Override
    protected String getWorkoutType() { return "Sports"; }

    /** @return the sports-specific values to save */
    @Override
    protected Object[] getWorkoutDetails() {
        return new Object[] { duration, intensity, distance };
    }
    
}