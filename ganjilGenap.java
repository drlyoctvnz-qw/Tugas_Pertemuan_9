import java.util.Scanner;
public class ganjilGenap {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int angka =0;

        System.out.print("Masukkan Angka = ");
        angka = sc.nextInt();

        //memanggil fungsi tanpa sout
        isGanjil(angka);
    }
    
    static boolean isGanjil (int a){
        if (a % 2 == 0) {
            System.out.println("Genap");
            return true;
        } else {
            System.out.println("Ganjil");
            return false;
        }
        
    }
}