package Day1;
public class variable_cons {
    public static void main(String[] args) {
        String name = "budi";
        int age = 22;
        int salary = 4000000;
        final int MIN_AGE = 21;
        final int MIN_SALARY = 3000000;


        System.out.println("Nama : " + name);
        System.out.println("Age : " + age);
        System.out.println("Minimum Age : " + MIN_AGE);
        
        System.out.println("=============");
        
        System.out.println(age >= MIN_AGE);
        System.out.println(salary >=  MIN_SALARY);
        System.out.println(age >= MIN_AGE && salary >= MIN_SALARY);


    }
}