/* Our group has only used resources indicated below that are allowable. Any use of AI
followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. */


public class User implements Saveable {
    private String name;
    private Double weight;
    private Double height;

    /**
     * Creates a new User object. Users have a name, weight, and height. 
     * User data is restored upon save data load in Main, that logic is not in here.
     * @param name The user's username, ideally also their real life name. Not a unique key and should not be used as such.
     * @param weight The user's weight, in Kilograms
     * @param height The user's height, in Centimeters
     */
    User(String name, double weight, double height) {
        this.name = name;
        this.weight = weight;
        this.height = height;
    }

    /** 
     * Returns the name of the current User object
     * @return User name
     */
    public String getName() {
        return this.name;
    }

    /**
     * Sets the name of the current User object
     * @param name The new name of the object.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the weight of the current User object
     * @return User weight (Kilograms) */
    public double getWeight() {
        return weight;
    }

    /**
     * Sets the weight of the current User object
     * @param weight The new weight to set the user weight to in Kilograms
     */
    public void setWeight(double weight) {
        this.weight = weight;
    }

    /**
     * Returns the height of the current User object
     * @return The user's height in cm
     */
    public double getHeight() {
        return height;
    }

    /**
     * Sets the height of the current User object
     * @param height The new height of the User
     */
    public void setHeight(double height) {
        this.height = height;
    }

    
    /**    (non-Javadoc)
     * User saveable inteface implementation
     * @see Saveable#save()
     */
    @Override 
    public void save() {
        Object[] savedObject = new Object[] { this.name, this.weight, this.height };
        SaveDataManager.saveDataRecieveUser(savedObject); // <- TODO: Modify SaveDataManager to handle Users as well as Workouts.
    }
}
