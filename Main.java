//Main class creates the user object and provides a menu
import java.util.GregorianCalendar;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.io.File;
import java.awt.Desktop;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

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
                logWorkoutFlow();
            }
            case 2 -> {
                System.out.println("DEBUG: View stats");
            }
            case 3 -> {
                System.out.println("DEBUG: Change weight or height");
            }
            case 4 -> {
                System.out.println("DEBUG: Quit");
            }
            case 99 -> {
                System.out.println("DEBUG: Delete save data");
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
    /**
     * Asks the user for the attributes needed for the abstract workout class and then asks the user for either cardio or strength input.
     *  @author Jose Lopez, gemini
     *  @version 1.00
    */
    public static void logWorkoutFlow(){
        int optionwrkt = 0;
        boolean check = false;
        while(check == false){
            try{
            System.out.println("What type of workout did you do?\nPress 1 for Cardio\nPress 2 for Strength");
            optionwrkt = input.nextInt();
            if(optionwrkt == 1 || optionwrkt == 2){
                check = true;
            } else {
                System.out.println("Please enter a valid number.");
            }
            } catch (InputMismatchException e){
                System.out.println("Please enter a valid number.");
                input.next();
            }
        }
        System.out.println("What type of exercise type did you do? (Open ended)\n");
        String extype = input.next();
        System.out.println("Rank the difficulty from 1-10?");
        int rank = input.nextInt();
        System.out.println("What was the specific date? Ex: Dec 3 2026");
        String indate = input.nextLine();
        // Gemini helped me with greg
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM d yyyy");
        LocalDate date = LocalDate.parse(indate, formatter);
        GregorianCalendar gregdate = new GregorianCalendar(
        date.getYear(),
        date.getMonthValue() -1,
        date.getDayOfMonth()
        );
        // gemini finished gregdate
        if(optionwrkt == 1) {
            System.out.println("Please enter your speed in meters per second as an integer. Ex: 5 would translate to 5 m/s");
            int uspeed = input.nextInt();
            System.out.println("Enter your inclination as a percentage (integer). Ex: 10 means 10% incline");
            int uinc = input.nextInt();
            System.out.println("Enter the intensity of the workout as a ranking from 1 to 10.");
            int uint = input.nextInt();
            System.out.println("Enter your effort as a ranking from 1 to 10.");
            int ueff = input.nextInt();
            CardioWorkout workout = new CardioWorkout(extype, rank, gregdate, uspeed, uinc, uint, ueff);
            workout.save();
        } else {
            System.out.println("Please enter your reps as an integer.");
            int ureps = input.nextInt();
            System.out.println("Enter your sets.");
            int usets = input.nextInt();
            System.out.println("Enter the weight.");
            int uweight = input.nextInt();
            StrengthWorkout workout = new StrengthWorkout(extype, rank, gregdate, ureps, usets, uweight);
            workout.save();
        }
    }
}