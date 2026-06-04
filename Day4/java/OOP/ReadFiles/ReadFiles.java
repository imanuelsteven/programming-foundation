package Day4.java.OOP.ReadFiles;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ReadFiles {
    public static List<Customer> fileReader(String filePath) throws IOException {
        List<Customer> data = new ArrayList<>();
        //[{},{},{}]

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            reader.readLine();

            String row;
            while ((row = reader.readLine()) != null) {
                // jupri,35,10000000
                String[] columns = row.split(",");
                // ['jupri', '35', '1000000']
                Customer customer = new Customer(
                    columns[0], Integer.parseInt(columns[1]), Double.parseDouble(columns[2])
                );
                // [customer1{nama: 'jupri', age: 35, salary: 1000000}, customr2{}]
                data.add(customer);
            }
        }

        return data;
    }
}

