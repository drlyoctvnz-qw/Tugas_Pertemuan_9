import java.util.Scanner;
public class Luas_Persegi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    
        int Panjang=0, Lebar=0 ;

        System.out.print("Masukan Panjang Persegi? ");
        Panjang = sc.nextInt();
        System.out.print("Masukan Lebar Persegi ? ");
        Lebar = sc.nextInt();

        System.out.println();

        System.out.println("Berikut Merupakan Luas Persegi = " + hitung_luas(Panjang, Lebar));
    }

    static int hitung_luas(int P, int L){

        int Luas = P*L; 

        return Luas; 
    }

}
