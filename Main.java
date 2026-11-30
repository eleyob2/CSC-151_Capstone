//Main class creates the user object and provides a menu
import java.util.Scanner;
public class Main {
    private static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Hello there.\nHave you already created an an account? (Y/N)");
        char option = input.next().charAt(0);
        /*String decision = switch(option){
            'Y' -> 
        }*/
    }
    public void NewUser(){
        System.out.println("Please fill in the following sections.\nName: ");
        String uname = input.next();
        System.out.println("Weight: ");
        Double uweight = input.nextDouble();
        System.out.println("Height (In cm): ");
        Double uheight = input.nextDouble();
        //User user = new User(uname, uweight, uheight);
    }
}