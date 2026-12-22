// Kelas utama perhitungan parkir kampus
public class Soal3ADT {

    // Tarif dan batas maksimal parkir harian
    private static final int TARIF_JAM_PERTAMA = 3000;
    private static final int TARIF_JAM_BERIKUTNYA = 2000;
    private static final int BIAYA_MAKSIMAL = 15000;

    // Hitung biaya tiap motor dan total pendapatan
    public static void main(String[] args) {
        int[] jamParkirMotor = {1, 4, 10};
        int totalPendapatan = 0;

        // Panggil ulang hitungBiaya untuk tiap durasi motor
        for (int i = 0; i < jamParkirMotor.length; i++) {
            int jam = jamParkirMotor[i];
            int biaya = hitungBiaya(jam);
            totalPendapatan += biaya;
            System.out.println("Motor " + (i + 1) + " (" + jam + " jam) : " + formatRupiah(biaya));
        }

        System.out.println("Total pendapatan  : " + formatRupiah(totalPendapatan));
    }

    // Hitung biaya parkir dengan batas maksimal harian
    public static int hitungBiaya(int jam) {
        if (jam <= 0) return 0; // Guard durasi tidak valid

        int biaya = jam == 1
                ? TARIF_JAM_PERTAMA
                : TARIF_JAM_PERTAMA + ((jam - 1) * TARIF_JAM_BERIKUTNYA);
        return Math.min(biaya, BIAYA_MAKSIMAL);
    }

    // Format angka menjadi Rupiah bertitik
    private static String formatRupiah(int nominal) {
        return "Rp" + String.format("%,d", nominal).replace(',', '.');
    }
}