//Main class creates the user object and provides a menu
import java.util.Scanner;
import java.io.File;
import java.awt.Desktop;
import java.io.IOException;

public class Main {
    private static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        
        File saveFile = new File("workoutSession.wrkt");
        User mainUser = new User("null", 0, 0);
        
        // ftue
        if (!saveFile.exists()) {
            System.out.print("Hello there.\nPlease create an account.");
            newUser();
        }
        else {
            System.out.println("Press 1 to create an account or 2 to log in.");
            int option = input.nextInt();
            switch(option){
                case 1 -> {
                    mainUser = newUser();
                } 
                case 2 -> mainUser = getUser();
                default -> {
                    try {
                        BassProImage();
                    } catch (IOException e) {
                        System.out.println("no bass pro");
                    }
                }
            }
        }

        System.out.println("Welcome to the workout tracker!");
        System.out.println("What's the plan for today " + mainUser.getName() + "?");
        
        System.out.print("Select an option 1-4:\n1: Log workout\n2: View stats\n3: Change your weight or height\n4: Save & quit");
        int option = input.nextInt();

        switch (option) {
            case 1 -> {
                System.out.println("DEBUG: Log new workout flow");
            }
            case 2 -> {
                System.out.println("DEBUG: View stats");
            }
            case 3 -> {
                System.out.println("DEBUG: Change weight or height");
            }
            case 4 -> {
                System.out.println("DEBUG: Quit");
                quitwrkt();
                break;
            }
            case 99 -> {
                System.out.println("DEBUG: Delete save data");
                deleteSaveData();
                break;
            }
        }
        

    }

    public static User newUser(){
        System.out.println("Please fill in the following sections.\nName: ");
        String uname = input.next();
        
        System.out.println("Weight: ");
        double uweight = input.nextDouble();
        
        System.out.println("Height (In cm): ");
        double uheight = input.nextDouble();
        
        User newUser = new User(uname, uweight, uheight);
        newUser.save();
        return newUser;
    }

    public static User getUser(){
        Object[] saveData = SaveDataManager.readSaveData("userData.wrkt");
        String uname = saveData[0].toString();
        double uheight = (double)saveData[1];
        double uweight = (double)saveData[2];
        return new User(uname, uweight, uheight);
    }


    public static void BassProImage() throws IOException {
        File imageFile = new File("OIP.webp");
        Desktop desktop = Desktop.getDesktop();

        desktop.open(imageFile);
    }

    public static void quitwrkt() {
        System.out.println("Goodbye!");
    }

    public static void deleteSaveData() {
        File saveFile = new File("workoutSession.wrkt");
        if (saveFile.exists()) {
            if (saveFile.delete()) {
                System.out.println("Save data deleted successfully.");
            } else {
                System.out.println("Failed to delete save data.");
            }
        } else {
            System.out.println("No save data found to delete.");
        }
    }
}