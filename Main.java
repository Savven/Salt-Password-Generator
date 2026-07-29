import java.util.Scanner;
import java.util.Random;

public class SaltPassword {
    public static void main (String[] args) {
        
        saltIt(); //Does all of the generating work
    }
    public static void saltIt() {
    
        //creates scanner that saves input as inputSeed
        Scanner inputSeed = new Scanner(System.in);
    
        //saves input as seed1 and passWord
        System.out.println("Enter seed: ");
        int seed1 = inputSeed.nextInt(); 
        inputSeed.nextLine();
    
        System.out.println("Enter a password: ");
        String passWord = inputSeed.nextLine();
    
        //generates and outputs the randomized salt & salted password
        Random random = new Random(seed1);
        String random2 =  " " + (passWord);
        String salt2 = ("") + (char)(random.nextInt(58) + 'A') + 
            (char)(random.nextInt(58) + 'A') + (char)(random.nextInt(58) + 'A') +
            (char)(random.nextInt(58) + 'A') + (char)(random.nextInt(58) + 'A');
        
        System.out.println("Salt: " + salt2);
        System.out.println("Salted password: " + (random2 + salt2));
    
        //closes scanner
        inputSeed.close();
    }
}