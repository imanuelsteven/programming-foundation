package read_write_files;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class membaca {
    public static void main(String[] args) {

        try (Scanner reader = new Scanner(new File("nulis.txt"))) {

            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }

        } catch (FileNotFoundException e) {
            System.out.println("File tidak ditemukan!");
        }
    }
}