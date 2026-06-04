package Day3.java.ClassAssesor;

public class RiskAssesor {

    public String assesor(Customer customer){
        double MANUAL_REVIEW_SALARY = 3_000_000; 
        double MIN_SALARY = 8_000_000; 
        int MIN_AGE = 21;

        if (customer.age < MIN_AGE) {
            return "Not Eligible!";
        }
        else if (customer.salary > MIN_SALARY) {
            return "Eligible!"; 
        }
        else if (customer.salary > MANUAL_REVIEW_SALARY) {
            return "Not Eligible!";
        }
        else {
            return "Not Eligible!";
        }
            
    }
    
}
