import java.util.Scanner;

/**
 *
 * @author kaisya cantiik
 * TUGAS PERTEMUAN KETIGA
 * B. NIM GENAP
 * NO 1
 */

public class tugaspert3_1 {
    public static void main(String[] args) {
        int x, y, z;
        Scanner input = new Scanner(System.in);

        System.out.println ("Masukkan nilai x, y, and z: ");
        x = input.nextInt();
        y = input.nextInt();
        z = input.nextInt();

        System.out.println("Nilai x: " + x);

        if (x >= 1000 ) {
            System.out.println("nilai x adalah ribuan");
        } else {
            System.out.println("nilai x bukan ribuan");
        }

        System.out.println("Nilai y: " + y);
        
        if (y >= 1000 ) {
            System.out.println("nilai y adalah ribuan");
        } else {
            System.out.println("nilai y bukan ribuan");
        }

        System.out.println("Nilai z: " + z);

        if (z >= 1000 ) {
            System.out.println("nilai z adalah ribuan");
        } else {
            System.out.println("nilai z bukan ribuan");
        }

    }
    
}
