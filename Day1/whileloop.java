package Day1;
import java.util.Scanner;

public class whileloop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.print("Apakah Kamu mau lanjut? (Y/N) : ");
            String choice = input.nextLine();
            if(choice.equalsIgnoreCase("n")){
                System.out.println("Sudah Ya :D");
                break;
            }
            else {
                System.out.println("ga berhenti");
            }
        }
        
    }
}
