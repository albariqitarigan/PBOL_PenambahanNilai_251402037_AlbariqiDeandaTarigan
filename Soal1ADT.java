// Mengimpor Scanner untuk membaca input jumlah pesanan dari pengguna
import java.util.Scanner;

// Mendefiniskelaskelas utama program kasir Warung Kopi Bu Sari
public class Soal1ADT {

    // Menyimpan harga satuan kopi agar tidak berulang di kode
    private static final int HARGA_KOPI = 5000;

    // Menyimpan harga satuan teh agar tidak berulang di kode
    private static final int HARGA_TEH = 3000;

    // Menyimpan batas minimal belanja untuk mendapat diskon
    private static final int BATAS_DISKON = 50000;

    // Menyimpan persentase diskon 10%
    private static final double PERSEN_DISKON = 0.10;

    // Menjalankan alur utama kasir dari input sampai cetak struk
    public static void main(String[] args) {
        // Menutup Scanner otomatis setelah blok selesai agar tidak bocor memori
        try (Scanner scanner = new Scanner(System.in)) {
            // Meminta jumlah kopi yang sudah divalidasi
            int jumlahKopi = bacaJumlahValid(scanner, "Jumlah kopi : ");

            // Meminta jumlah teh yang sudah divalidasi
            int jumlahTeh = bacaJumlahValid(scanner, "Jumlah teh  : ");

            // Menghitung total sebelum diskon dari harga satuan dikali jumlah gelas
            int totalHarga = (jumlahKopi * HARGA_KOPI) + (jumlahTeh * HARGA_TEH);

            // Menerapkan diskon 10% jika total memenuhi batas minimal
            int diskon = totalHarga >= BATAS_DISKON
                    ? (int) Math.round(totalHarga * PERSEN_DISKON) : 0;

            // Menghitung nominal akhir yang harus dibayar pembeli
            int totalBayar = totalHarga - diskon;

            // Menampilkan total harga sebelum diskon
            System.out.println("Total harga : " + formatRupiah(totalHarga));

            // Menampilkan potongan diskon yang didapat
            System.out.println("Diskon      : " + formatRupiah(diskon));

            // Menampilkan total akhir pembayaran
            System.out.println("Total bayar : " + formatRupiah(totalBayar));
        }
    }

    // Memastikan input berupa bilangan bulat minimal 0
    private static int bacaJumlahValid(Scanner scanner, String label) {
        // Mengulang sampai pengguna memasukkan nilai yang valid
        while (true) {
            // Menampilkan label input
            System.out.print(label);

            // Mengecek apakah input dapat dibaca sebagai integer
            if (scanner.hasNextInt()) {
                // Mengambil nilai integer dari input
                int nilai = scanner.nextInt();

                // Menerima nilai jika tidak negatif
                if (nilai >= 0) {
                    // Mengembalikan jumlah pesanan yang valid
                    return nilai;
                }

                // Memberi tahu bahwa jumlah tidak boleh negatif
                System.out.println("Input tidak boleh negatif. Coba lagi.");
            } else {
                // Memberi tahu bahwa input harus angka bulat
                System.out.println("Input harus berupa angka bulat. Coba lagi.");

                // Membuang token tidak valid agar loop tidak berputar tanpa henti
                scanner.next();
            }
        }
    }

    // Mengubah angka menjadi format Rupiah dengan pemisah titik ribuan
    private static String formatRupiah(int nominal) {
        // Mengembalikan teks Rupiah siap tampil
        return "Rp" + String.format("%,d", nominal).replace(',', '.');
    }
}