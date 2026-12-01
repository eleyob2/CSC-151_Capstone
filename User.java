// User class logs a users: name, weight, and height


public class User {
    
    private String name;
    private Double weight;
    private Double height;

    User(String name, Double weight, Double height) {
        this.name = name;
        this.weight = weight;
        this.height = height;
    }

    /** 
     * returns the name of the user
     * @return name */
    public String getName() {
        return name;
    }
    /**
     * sets the name of the user
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * returns the weight of the user
     * @return weight */
    public Double getWeight() {
        return weight;
    }

    /**
     * sets the weight of the user
     * @param weight
     */
    public void setWeight(Double weight) {
        this.weight = weight;
    }

    /**
     * returns the height of the user
     * @return height */
    public Double getHeight() {
        return height;
    }

    /**
     * sets the height of the user
     * @param height
     */
    public void setHeight(Double height) {
        this.height = height;
    }
}
