/* Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. */

// Author: Jose Antonio Lopez Vera Livia
// Date 12/1/2026

import java.util.GregorianCalendar;

/**
 * A cardio workout that records speed, incline, intensity, and effort.
 * @author AI
 */
public class CardioWorkout extends Workout {
    private String id;
    private String exerciseType;
    private int difficulty;
    private GregorianCalendar date;
    private int speed;
    private int inclination;
    private int intensity;
    private int effort;

    /**
     * Creates a cardio workout with its exercise and cardio measurements.
     * @param exerciseType cardio exercise name
     * @param difficulty perceived difficulty from 1 to 5
     * @param date workout date and time
     * @param speed speed value
     * @param inclination incline value
     * @param intensity intensity value from 1 to 5
     * @param effort perceived effort value from 1 to 5
     */

    public CardioWorkout(String exerciseType, int difficulty, GregorianCalendar date, int speed, int inclination, int intensity, int effort){
        super(exerciseType, difficulty, date);
        this.speed = speed;
        this.inclination = inclination;
        this.intensity = intensity;
        this.effort = effort;
    }

    /** @return cardio speed value */
    public int getSpeed() { return speed; }
    /** @param speed new speed value */
    public void setSpeed(int speed) { this.speed = speed; }
    /** @return incline value */
    public int getInclination() { return inclination; }
    /** @param inclination new incline value */
    public void setInclination(int inclination) { this.inclination = inclination; }
    /** @return intensity value */
    public int getIntensity() { return intensity; }
    /** @param intensity new intensity value */
    public void setIntensity(int intensity) { this.intensity = intensity; }
    /** @return perceived effort value */
    public int getEffort() { return effort; }
    /** @param effort new perceived effort value */
    public void setEffort(int effort) { this.effort = effort; }

    /** @return cardio type label saved with this workout */
    @Override
    protected String getWorkoutType() { return "Cardio"; }

    /** @return the cardio-specific values to save */
    @Override
    protected Object[] getWorkoutDetails() {
        return new Object[] { speed, inclination, intensity, effort };
    }

    /**    (non-Javadoc)
     * CardioWorkout save interface implementation
     * @see Workout#save()
     */
    @Override
    public void save() {
        Object[] savedObject = new Object[] { id, exerciseType, difficulty, date, "Cardio", speed, inclination, intensity, effort };
        SaveDataManager.saveDataReceiveWorkout(savedObject, this.id);
    }
}
