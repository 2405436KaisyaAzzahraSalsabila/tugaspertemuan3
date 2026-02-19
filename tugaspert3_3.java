import java.util.Scanner;
/**
 *
 * @author kaisya cantiik
 * TUGAS PERTEMUAN KETIGA
 * B. NIM GENAP
 * NO 3
*/

public class tugaspert3_3 {
    public static void main(String[] args) {
        int a = 1500; // parkir 2 jam 1500
        int b = 1000; // parkir 1 jam berikutnya 1000

        int x; // jam masuk
        int y; // jam keluar


        Scanner input = new Scanner(System.in);

        System.out.println("masukkan jam masuk: " );
        x = input.nextInt();
        System.out.println("masukkan jam keluar: " );
        y = input.nextInt();

        int durasi = y - x;

        System.out.println("durasi parkir: " + durasi + " jam");

        int biaya;
        if (durasi <= 2) {
            biaya = a;
        } else {
            biaya = a + (durasi - 2) * b;
        }

        System.out.println("biaya parkir: " + biaya);
    }
}