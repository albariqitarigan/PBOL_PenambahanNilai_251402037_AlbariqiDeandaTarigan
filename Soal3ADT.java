// Mendefinisikan kelas utama perhitungan biaya parkir kampus
public class Soal3ADT {

    // Menyimpan tarif jam pertama
    private static final int TARIF_JAM_PERTAMA = 3000;

    // Menyimpan tarif tiap jam berikutnya
    private static final int TARIF_JAM_BERIKUTNYA = 2000;

    // Menyimpan batas maksimal biaya parkir harian
    private static final int BIAYA_MAKSIMAL = 15000;

    // Menghitung biaya tiap motor dan total pendapatan harian
    public static void main(String[] args) {
        // Menyimpan durasi parkir tiga motor
        int[] jamParkirMotor = {1, 4, 10};

        // Menyiapkan akumulator total pendapatan
        int totalPendapatan = 0;

        // Memanggil ulang method hitungBiaya untuk setiap durasi motor
        for (int i = 0; i < jamParkirMotor.length; i++) {
            // Mengambil durasi parkir motor ke-(i+1)
            int jam = jamParkirMotor[i];

            // Menghitung biaya parkir motor tersebut
            int biaya = hitungBiaya(jam);

            // Menambahkan biaya ke total pendapatan
            totalPendapatan += biaya;

            // Menampilkan biaya parkir per motor
            System.out.printf("Motor %d (%2d jam) : %s%n",
                    i + 1, jam, formatRupiah(biaya));
        }

        // Menampilkan total pendapatan seluruh motor
        System.out.println("Total pendapatan : " + formatRupiah(totalPendapatan));
    }

    // Menghitung biaya parkir sesuai tarif dan batas maksimal harian
    public static int hitungBiaya(int jam) {
        // Mengembalikan 0 untuk durasi tidak valid
        if (jam <= 0) {
            // Nilai biaya saat durasi nol atau negatif
            return 0;
        }

        // Menghitung tarif jam pertama ditambah sisa jam jika lebih dari 1 jam
        int biaya = jam == 1
                ? TARIF_JAM_PERTAMA
                : TARIF_JAM_PERTAMA + ((jam - 1) * TARIF_JAM_BERIKUTNYA);

        // Membatasi biaya agar tidak melewati tarif maksimal harian
        return Math.min(biaya, BIAYA_MAKSIMAL);
    }

    // Mengubah angka menjadi format Rupiah dengan pemisah titik ribuan
    private static String formatRupiah(int nominal) {
        // Mengembalikan teks Rupiah siap tampil
        return "Rp" + String.format("%,d", nominal).replace(',', '.');
    }
}