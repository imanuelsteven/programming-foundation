package Day2.Modularity_Java.ReadFiles;

import java.util.List;

public class MainUsingFiles {
    public static void main(String[] args) {
            String filePath = args[0];
        try {
            List<InputHolder> data = BacaData.bacaFile(filePath); // method

            for (InputHolder row : data) {
                String decision = EligibleCheck.checkEligible(row.age, row.salary);
                System.out.println("Nama : " + row.name);
                System.out.println("Usia : " + row.age);
                System.out.println("Penghasilan : " + row.salary);
                System.out.println("Kepuusan Final : " + decision);
                System.out.println("===========================");

            }
            System.out.println("Selesai Guys!");
        } catch (Exception error) {
            System.out.println("Gagal membaca file: " + error.getMessage());
        }
    }
}


