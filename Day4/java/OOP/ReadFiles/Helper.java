package Day4.java.OOP.ReadFiles;

import java.util.HashMap;

public class Helper {

    public void outputCheck(Customer customer, String decision){
        System.out.println("Nama : " + customer.name);
                System.out.println("Usia : " + customer.age);
                System.out.println("Penghasilan : " + customer.salary);
                System.out.println("Keputusan Final : " + decision);
                System.out.println("===========================");
    }

    public void update_summary (HashMap<String, Integer>summary, String decision){
        summary.put(decision, summary.getOrDefault(decision, 0) + 1);
    }

    public void printSummary (HashMap<String, Integer>summary){
        System.out.println(summary);
    }


    
}
