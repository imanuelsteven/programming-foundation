package Day1;
import java.util.Scanner;
public class beginner_logic {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        int MINIMUM_AGE = 21;
        int MINIMUM_SALARY = 3_000_000;
        
        while (true) {
        System.out.print("Masukan Nama Anda :");
        String nama = input.nextLine();
        
        System.out.print("Masukan Usia Anda :");
        int age = input.nextInt();
        input.nextLine(); // Consume the newline character

        System.out.print("Masukan Penghasilan Anda :");
        double penghasilan = input.nextDouble();
        input.nextLine(); // Consume the newline character

        if(age >= MINIMUM_AGE && penghasilan >= MINIMUM_SALARY) {
            System.out.println("Hai " +  nama + " -> " + "Umurmu; "+ age + " dan " + 
            "Penghasilanmu; " + "Rp."+ penghasilan +  " Eligible!");
        }
        else {
            System.out.println("Hai " +  nama + " -> " + "Umurmu; "+ age + " dan " + 
            "Penghasilanmu; " + "Rp."+ penghasilan +  " Not Eligible!");
            break;
        }
        }
        input.close();
    }
}
