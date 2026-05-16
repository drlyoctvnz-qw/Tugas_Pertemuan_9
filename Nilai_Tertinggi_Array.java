import java.util.Scanner;
public class Nilai_Tertinggi_Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah data Nilai: ");
        int n = sc.nextInt();
        System.out.println();

        int[] nilai = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan nilai ke-" + (i + 1) + ": ");
            nilai[i] = sc.nextInt();
            System.out.println();
        }

        int nilaiMax = getNilaiMax(nilai);

        System.out.println("Nilai terbesar adalah: " + nilaiMax);

        sc.close();
    }

    public static int getNilaiMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i]; 
            }
        }

        return max;
    }
}
