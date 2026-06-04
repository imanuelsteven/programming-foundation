package Day4.java.OOP.ReadFiles;
import java.util.HashMap;
import java.util.List;


public class Main {
    public static void main(String[] args) {
            String filePath = args[0];
            Helper helper = new Helper();

            HashMap<String, Integer> summary = new HashMap<>();
            summary.put("Eligible!", 0);
            summary.put("Not Eligible!", 0);
            summary.put("Manual Review!", 0);

        try {
            List<Customer> data = ReadFiles.fileReader(filePath); // method

            for (Customer row : data) {
                String decision = RiskAssesor.assess(row.age, row.salary);
                helper.outputCheck(row, decision);
                helper.update_summary(summary, decision);

            }
            helper.printSummary(summary);
            System.out.println("Selesai Guys!");
        } catch (Exception error) {
            System.out.println("Gagal membaca file: " + error.getMessage());
        }
    }
}