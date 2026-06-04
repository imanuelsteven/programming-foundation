package Day4.java.BigO;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.*;
import java.util.Scanner;
import java.util.Set;

public interface BigO {
    public static void main(String[] args) {
        List<String> applicants = Arrays.asList(
                "Rina",
                "Budi",
                "Andi",
                "Sari"
        );

        String[] applicantss = {};

        List<String> existingLoans = Arrays.asList(
                "Budi",
                "Budi",
                "Sari"
        );

        LinkedHashSet<String> loanSet = new LinkedHashSet<>(existingLoans);

        Collections.addAll(loanSet, applicantss);
        for(String applicant : applicants){
            if(loanSet.contains(applicant)){
                System.out.println(applicant + " --> Manual Review!");
            }
            else {
                System.out.println(applicant + " --> Tidak Hutank!");
            }
        }
    }
}
