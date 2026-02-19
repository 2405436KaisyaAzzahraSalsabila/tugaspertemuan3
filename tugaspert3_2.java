import java.util.Scanner;
/**
 *
 * @author kaisya cantiik
 * TUGAS PERTEMUAN KETIGA
 * B. NIM GENAP
 * NO 2
*/

public class tugaspert3_2 {
    public static void main(String[] args) {
        int x, y, z;
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nilai x, y, and z: ");
        x = input.nextInt();
        y = input.nextInt();
        z = input.nextInt();

        System.out.println("Nilai x: " + x);
        System.out.println("Nilai y: " + y);
        System.out.println("Nilai z: " + z);

        if (x > y && x > z) {
            System.out.println("nilai terbesar dari " + x + ", " + y + ", " + z + " adalah: " + x);
        } else if (y > x && y > z) {
            System.out.println("nilai terbesar dari " + x + ", " + y + ", " + z + " adalah: " + y);
        } else {
            System.out.println("nilai terbesar dari " + x + ", " + y + ", " + z + " adalah: " + z);
        } 
    }
}
