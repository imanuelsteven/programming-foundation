package Day1;
import java.util.Scanner;

public class if_else_konsonan {
    public static void main(String[] args) {
        final String vocal = "aiueo";

        Scanner input = new Scanner(System.in);
        while (true) {
                System.out.print("Masukan huruf kamu : ");
        String huruf = input.nextLine().toLowerCase();

        if(vocal.contains(huruf)){
            System.out.println(huruf + " Huruf kamu Vocal!");
        }
        else{
            System.out.println(huruf + " Huruf kamu konsonan");
        }

        // input.close();
    }

    }
}
