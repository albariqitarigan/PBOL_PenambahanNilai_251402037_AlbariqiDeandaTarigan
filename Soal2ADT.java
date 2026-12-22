// Kelas utama rekap nilai kuis Andi
public class Soal2ADT {

    // Ambang batas rata-rata kelulusan
    private static final double BATAS_LULUS = 70.0;

    // Hitung rata-rata, nilai ekstrem, dan status kelulusan
    public static void main(String[] args) {
        int[] nilaiKuis = {70, 85, 90, 60, 75};

        // Cegah pembagian nol jika array kosong
        if (nilaiKuis.length == 0) {
            System.out.println("Data nilai kosong.");
            return;
        }

        // Akumulasi total serta inisialisasi nilai min/max awal
        int totalNilai = 0;
        int nilaiTertinggi = nilaiKuis[0];
        int nilaiTerendah = nilaiKuis[0];

        // Telusuri semua nilai untuk total, max, dan min
        for (int i = 0; i < nilaiKuis.length; i++) {
            totalNilai += nilaiKuis[i];
            if (nilaiKuis[i] > nilaiTertinggi) {
                nilaiTertinggi = nilaiKuis[i];
            }
            if (nilaiKuis[i] < nilaiTerendah) {
                nilaiTerendah = nilaiKuis[i];
            }
        }

        // Cast ke double agar rata-rata tidak terpotong
        double rataRata = (double) totalNilai / nilaiKuis.length;
        String status = tentukanStatus(rataRata);

        // Cetak hasil evaluasi kuis
        System.out.printf("Rata-rata     : %.1f%n", rataRata);
        System.out.println("Nilai tertinggi: " + nilaiTertinggi);
        System.out.println("Nilai terendah: " + nilaiTerendah);
        System.out.println("Status        : " + status);
    }

    // Tentukan status Lulus atau Remedial
    private static String tentukanStatus(double rataRata) {
        return rataRata >= BATAS_LULUS ? "Lulus" : "Remedial";
    }
}