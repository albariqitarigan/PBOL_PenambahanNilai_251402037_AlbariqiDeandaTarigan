// Mendefinisikan kelas utama rekap nilai kuis Andi
public class Soal2ADT {

    // Menyimpan batas minimal rata-rata untuk lulus
    private static final double BATAS_LULUS = 70.0;

    // Menghitung rata-rata, nilai tertinggi, terendah, dan status kelulusan
    public static void main(String[] args) {
        // Menyimpan 5 nilai kuis praktikum Andi
        int[] nilaiKuis = {70, 85, 90, 60, 75};

        // Mencegah pembagian nol jika array kosong
        if (nilaiKuis.length == 0) {
            // Memberi tahu bahwa belum ada nilai
            System.out.println("Data nilai kosong.");

            // Menghentikan eksekusi lebih awal
            return;
        }

        // Menyiapkan akumulator total nilai
        int totalNilai = 0;

        // Menjadikan elemen pertama sebagai nilai tertinggi awal
        int nilaiTertinggi = nilaiKuis[0];

        // Menjadikan elemen pertama sebagai nilai terendah awal
        int nilaiTerendah = nilaiKuis[0];

        // Menelusuri seluruh elemen array untuk total, max, dan min
        for (int i = 0; i < nilaiKuis.length; i++) {
            // Menambahkan nilai kuis ke total
            totalNilai += nilaiKuis[i];

            // Memperbarui nilai tertinggi jika ditemukan nilai lebih besar
            if (nilaiKuis[i] > nilaiTertinggi) {
                // Menyimpan nilai tertinggi baru
                nilaiTertinggi = nilaiKuis[i];
            }

            // Memperbarui nilai terendah jika ditemukan nilai lebih kecil
            if (nilaiKuis[i] < nilaiTerendah) {
                // Menyimpan nilai terendah baru
                nilaiTerendah = nilaiKuis[i];
            }
        }

        // Mengonversi pembagian ke double agar pecahan tidak terpotong
        double rataRata = (double) totalNilai / nilaiKuis.length;

        // Menentukan status berdasarkan rata-rata kuis
        String status = tentukanStatus(rataRata);

        // Menampilkan rata-rata dengan satu angka desimal
        System.out.printf("Rata-rata      : %.1f%n", rataRata);

        // Menampilkan nilai tertinggi
        System.out.println("Nilai tertinggi: " + nilaiTertinggi);

        // Menampilkan nilai terendah
        System.out.println("Nilai terendah : " + nilaiTerendah);

        // Menampilkan status akhir
        System.out.println("Status         : " + status);
    }

    // Menentukan Lulus atau Remedial berdasarkan ambang batas
    private static String tentukanStatus(double rataRata) {
        // Mengembalikan status sesuai aturan kelulusan
        return rataRata >= BATAS_LULUS ? "Lulus" : "Remedial";
    }
}