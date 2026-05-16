import java.util.Scanner;
public class P_9_Kalkulator {
    

    private static double tambah(double a, double b) {
        return a+b;
    }

    private static double kurang(double a, double b) {
        return a-b;
    }

    private static double kali(double a, double b) {
        return a*b;
    }

    private static double bagi(double a, double b) {
        return a/b;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukan Angka Pertama = ");
        double a = sc.nextDouble();

        System.out.print("Masukan Angka Kedua = ");
        double b = sc.nextDouble();

        System.out.print("Masukan Operasi (+ - * /) = ");
        char op = sc.next() .charAt(0);
        System.out.println();

        double hasil = 0;

        switch (op) {
            case '+': hasil = tambah(a,b);
                break;
            case '-': hasil = kurang(a, b);
                break;
            case '*': hasil = kali(a, b);
                break;
            case '/': hasil = bagi(a, b);
                break;
        }
        System.out.println("Jenis OP : "+op);
        System.out.println("Hasil: "+a+" "+op+" "+b+" = " + hasil);
    }
}