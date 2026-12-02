//Main class creates the user object and provides a menu
import java.util.Scanner;
import java.io.File;
import java.awt.Desktop;
import java.io.IOException;

public class Main {
    private static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        
        File saveFile = new File("workoutSession.wrkt");
        
        // ftue
        if (!saveFile.exists()) {
            System.out.print("Hello there.\nPlease create an account.");
            newUser();
        }
        else {
            System.out.println("Press 1 to create an account or 2 to log in.");
            int option = input.nextInt();
            switch(option){
                case 1 -> newUser();
                case 2 -> getUser();
                default -> {
                    try {
                        BassProImage();
                    } catch (IOException e) {
                        System.out.println("no bass pro");
                    }
                }
            }
        }
        

    }

    public static User newUser(){
        System.out.println("Please fill in the following sections.\nName: ");
        String uname = input.next();
        System.out.println("Weight: ");
        Double uweight = input.nextDouble();
        System.out.println("Height (In cm): ");
        Double uheight = input.nextDouble();
        return new User(uname, uweight, uheight);
    }

    public static User getUser(){
        String uname = SaveDataManager.readSaveData("UserSave1.00")[0].toString();
        int uheight = (int)SaveDataManager.readSaveData("UserSave1.00")[1];
        int uweight = (int)SaveDataManager.readSaveData("UserSave1.00")[2];
        return new User(uname, uweight, uheight);
    }


    public static void BassProImage() throws IOException {
        File imageFile = new File("OIP.webp");
        Desktop desktop = Desktop.getDesktop();

        desktop.open(imageFile);
    }
}