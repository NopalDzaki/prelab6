import java.util.Scanner;
import java.io.InputStream;

/**
 * ES234211 - Programming Fundamental
 * Genap, 2025/2026
 * Labwork      : 06
 * Part         : A
 * Student ID   : 5026251219
 * Full Name    : Naufal Dzaki Al Thaafah
 * Class        : C
 *
 * Step by Step Problem Solving:
 * Input        : File "pirateCode.txt" melalui getResourceAsStream
 *                Baris pertama: T (jumlah kasus uji)
 *                2*T baris berikutnya: kata kode dan karakter target
 * Steps        :
 * 1. baca file input menggunakan getResourceAsStream
 * 2. baca jumlah T kasus uji
 * 3. untuk setiap kasus uji, baca kata kode dan karakter target
 * 4. panggil metode rekursif pirateCode(kata, target)
 *    - kasus dasar: jika kata kosong, kembalikan 0
 *    - kasus rekursif: cek karakter pertama, tambahkan 1 jika cocok, panggil rekursi pada substring(1)
 * 5. menceetak hasil untuk setiap kasus uji
 * Output       : jumlah kemunculan karakter target pada setiap kata kode
 */

public class Main {

    // metode rekursif untk menghitung kemunculan karakter target di kata
    public static int pirateCode(String kata, char target) {
        if (kata.length() == 0) {
            return 0;
        }
        int hitung = (kata.charAt(0) == target) ? 1 : 0;
        return hitung + pirateCode(kata.substring(1), target);
    }

    public static void main(String[] args) {
        try {
            // ngambil data dari pirateCode.txt
            InputStream input = Main.class.getResourceAsStream("pirateCode.txt");
            if (input == null) {
                System.out.println("File tidak ditemukan!");
                return;
            }
            Scanner sc = new Scanner(input);

            int T = Integer.parseInt(sc.nextLine().trim()); 

            for (int i = 0; i < T; i++) {
                String kata = sc.nextLine().trim();
                char target = sc.nextLine().trim().charAt(0);

                int hasil = pirateCode(kata, target);
                System.out.println(hasil);
            }

            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}