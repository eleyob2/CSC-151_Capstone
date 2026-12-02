import java.util.GregorianCalendar;
import java.util.Comparator;

public abstract class CardioWorkout extends Workout implements Comparator<CardioWorkout> {
    private int speed;
    private int inclination;
    private int intensity;
    private int effort;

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
    /**
     * compares the workout id to the given id
     * @param id
     * @return
     */
    public boolean compareData(String id){
        if (id.equals(getID())) {
            System.out.println("Workout ID: " + getID());
            return true;
        } else {
            System.out.println("No workout found with the given ID.");
            return false;
        }
    }
}
