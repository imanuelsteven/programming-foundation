package Day4.java.OOP;

public abstract class Superhero {
    String nama;
    int usia;

    public void Power (){
        System.out.println("Woi");
    };

    public Superhero(String nama, int usia){
        this.nama = nama;
        this.usia = usia;

    }
}

class Superman extends Superhero {
    int panjangJubah;
    public Superman (String nama, int usia, int panjangJubah) {
        super(nama, usia);
        this.panjangJubah =  panjangJubah;
    }

    public void Power(String name) {
        System.out.println("WOIIIICUK" + name);
    }
}



