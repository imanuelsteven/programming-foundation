package Day1;
public class loopwhile {
public static void main(String[] args) {
    int hitung = 1;

    // while (hitung <=10){
    //     System.out.println("hai kayla " + hitung);
    //     hitung += 1;
    // }
    while (hitung <=10){
        if(hitung == 3){
            hitung++;
            continue;
        }
        System.out.println("hai kayla " + hitung);
        hitung += 1;
    }
}    
}
