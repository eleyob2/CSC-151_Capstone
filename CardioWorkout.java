/* Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. */

// Author: Jose Antonio Lopez Vera Livia
// Date 12/1/2026

import java.util.GregorianCalendar;
public abstract class CardioWorkout extends Workout {
    private String id;
    private String exerciseType;
    private int difficulty;
    private GregorianCalendar date;
    private int speed;
    private int inclination;
    private int intensity;
    private int effort;

    /**
     * Creates a strength workout with its exercise and workout details.
     * @param exerciseType the type of exercise
     * @param difficulty the difficulty of the workout
     * @param date the date of the workout
     * @param speed the speed of the cardio exercise
     * @param inclination the inclination of the cardio exercise
     * @param intensity the intensity of the cardio exercise
     * @param effort the effort of the cardio exercise
     */

    CardioWorkout(String exerciseType, int difficulty, GregorianCalendar date, int speed, int inclination, int intensity, int effort){
        super(exerciseType, difficulty, date);
        this.speed = speed;
        this.inclination = inclination;
        this.intensity = intensity;
        this.effort = effort;
    }
    /**
    * returns the speed
    * @return speed
    */
    public int getSpeed() {
        return speed;
    }
    /**
     * sets the speed
     * @param speed
     */
    public void setSpeed(int speed){
        this.speed = speed;
    }
    /**
    * returns the inclination
    * @return inclination
    */
    public int getInclination() {
        return inclination;
    }
    /**
     * sets the inclination
     * @param inclination
     */
    public void setInclination(int inclination){
        this.inclination = inclination;
    }
    /**
    * returns the intensity
    * @return intensity
    */
    public int getIntensity() {
        return intensity;
    }
    /**
     * sets the intensity
     * @param intensity
     */
    public void setIntensity(int intensity){
        this.intensity = intensity;
    }
    /**
    * returns the effort
    * @return effort
    */
    public int getEffort() {
        return effort;
    }
    /**
     * sets the effort
     * @param effort
     */
    public void setEffort(int effort){
        this.effort = effort;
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
