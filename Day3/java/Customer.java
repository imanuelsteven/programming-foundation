package Day3.java;

public class Customer {
    String name;
    int age;
    double salary;
    double existingLoans ;
    
    public Customer (String name, int age,double salary, double existingLoans){
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.existingLoans = existingLoans;
    }

    public void showSummary (String name, int age, double salary){
        System.out.println("Nama : " + name);
        System.out.println("Usia : " + age);
        System.out.println("Penghasilan : " + salary);
    }

    public double debtBurdenRatio(double existingLoans, double salary) {
        double dbr = (existingLoans/salary) *100;
        return dbr;
    }

    public void showFullReport(){
        showSummary(name, age, salary);
        double dbr = debtBurdenRatio(existingLoans, salary);

        System.out.println("Nama : " + name);
        System.out.println("Usia : " + age);
        System.out.println("Penghasilan : " + salary);
        System.out.println("Debt Burden Ratio : " + dbr);
    }
}
