import java.util.GregorianCalendar;

public class StrengthWorkout extends Workout {
    
    int reps;
    int sets;
    int weight;

    public StrengthWorkout( String exerciseType, int difficulty, GregorianCalendar date, int reps, int sets, int weight) {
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
    
     /**
     * compares the workout id to the given id
     * @param id
     * @return
     */
    public boolean compareData(String id) {
        if (id.equals(getID())) {
            System.out.println("Workout ID: " + getID());
            return true;
        } else {
            System.out.println("No workout found with the given ID.");
            return false;
        }
    }
}
