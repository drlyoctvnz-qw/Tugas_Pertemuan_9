import java.util.Scanner;
public class Hitung_Luas_Overloading {
    static int pj, lb;
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

         int Panjang=0, Lebar=0 ;

        System.out.print("Masukan Panjang Persegi (pj)? ");
        Panjang = sc.nextInt();
        System.out.print("Masukan Lebar Persegi (lb)? ");
        Lebar = sc.nextInt();

        System.out.println();

        System.out.println("Berikut Merupakan Luas Persegi = " + hitung_luas());
        
    }

    static int Hitung_Luas() {
    int Luas = pj*lb;
    return Luas;
    }
    
}