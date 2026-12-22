// Impor Scanner untuk input jumlah pesanan
import java.util.Scanner;

// Kelas utama kasir Warung Kopi Bu Sari
public class Soal1ADT {

    // Tarif satuan dan aturan diskon
    private static final int HARGA_KOPI = 5000;
    private static final int HARGA_TEH = 3000;
    private static final int BATAS_DISKON = 50000;
    private static final double PERSEN_DISKON = 0.10;

    // Entry point program kasir
    public static void main(String[] args) {
        // Tutup Scanner otomatis setelah selesai
        try (Scanner scanner = new Scanner(System.in)) {
            // Baca jumlah kopi dan teh yang valid
            int jumlahKopi = bacaJumlahValid(scanner, "Jumlah kopi : ");
            int jumlahTeh = bacaJumlahValid(scanner, "Jumlah teh  : ");

            // Hitung total, diskon 10% jika memenuhi syarat, lalu total bayar
            int totalHarga = (jumlahKopi * HARGA_KOPI) + (jumlahTeh * HARGA_TEH);
            int diskon = totalHarga >= BATAS_DISKON
                    ? (int) Math.round(totalHarga * PERSEN_DISKON)
                    : 0;
            int totalBayar = totalHarga - diskon;

            // Cetak ringkasan transaksi dalam format Rupiah
            System.out.println("Total harga : " + formatRupiah(totalHarga));
            System.out.println("Diskon      : " + formatRupiah(diskon));
            System.out.println("Total bayar : " + formatRupiah(totalBayar));
        }
    }

    // Validasi input agar berupa bilangan bulat non-negatif
    private static int bacaJumlahValid(Scanner scanner, String label) {
        while (true) {
            System.out.print(label);
            if (scanner.hasNextInt()) {
                int nilai = scanner.nextInt();
                if (nilai >= 0) {
                    return nilai;
                }
                System.out.println("Input tidak boleh negatif. Coba lagi.");
            } else {
                System.out.println("Input harus berupa angka bulat. Coba lagi.");
                scanner.next(); // Buang token invalid agar loop tidak macet
            }
        }
    }

    // Format angka menjadi Rupiah bertitik
    private static String formatRupiah(int nominal) {
        return "Rp" + String.format("%,d", nominal).replace(',', '.');
    }
}