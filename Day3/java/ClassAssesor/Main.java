package Day3.java.ClassAssesor;

public class Main {
    public static void main(String[] args) {

        // Bikin objek customer - dari clas customer
        Customer Customer1 = new Customer("Joko Anwar", 39, 10_000_000);
        
        //Bikin objek Risk assesor untuk akses method asses
        RiskAssesor assesor = new RiskAssesor();

        // Simpan hasil asses dari method assesor di class RiskAssesor()
        String assesResult = assesor.assesor(Customer1);
        
        System.out.println("Nama : " + Customer1.name);
        System.out.println("Usia : " + Customer1.age);
        System.out.println("Salary : " + Customer1.salary);
        System.out.println("Hasil Keputasan : " + assesResult);
    }

}
