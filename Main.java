//Main class creates the user object and provides a menu
import java.util.Scanner;
import java.io.File;

public class Main {
    private static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        
        File saveFile = new File("workoutSession.wrkt");
        
        // ftue
        if (!saveFile.exists()) {
            System.out.print("Please create an account.\n");
            NewUser();
        }
        else {
            System.out.println("Press 1 to create an account or 2 to log in.");
            int option = input.nextInt();
            switch(option){
                case 1 -> NewUser();
                case 2 -> getUser();
                
            }
        }
        

    }

    public static User NewUser(){
        System.out.println("Please fill in the following sections.\nName: ");
        String uname = input.next();
        System.out.println("Weight: ");
        Double uweight = input.nextDouble();
        System.out.println("Height (In cm): ");
        Double uheight = input.nextDouble();
        return new User(uname, uweight, uheight);
    }
    public static User getUser() {
        //return new User(uname, uweight, uheight);
    }
}