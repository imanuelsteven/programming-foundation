package Day1;
import java.util.Scanner;

public class inputan {


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukan nama: ");
        String nama = input.nextLine();

        System.out.print("Masukan Usia: ");
        int age = input.nextInt();
        
        System.out.print("halo Namaku " + nama + ", Usiaku " + age );

        input.close();

    }


    
}
