package read_write_files;

import java.io.FileWriter;
import java.io.IOException;

public class menulis {
    public static void main(String[] args) {

        try {
            FileWriter writer = new FileWriter("read_write_files/nulispakejava.txt", true);

            writer.write("Halo ini baris pertama\n");
            writer.write("Ini baris kedua\n");
            writer.write("Ini baris ketiga\n");

            writer.close();

            System.out.println("Berhasil menulis ke file!");
        } catch (IOException e) {
            System.out.println("Terjadi error saat menulis file!");
        }
    }
}