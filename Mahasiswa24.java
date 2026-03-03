public class Mahasiswa24 {
    String nim;
    String nama;
    int tahunMasuk;
    MataKuliah24[] ambilMK;
    int jumlahMK;

    public Mahasiswa24(String nim, String nama, int tahunMasuk, int maxMK) {
        this.nim = nim;
        this.nama = nama;
        this.tahunMasuk = tahunMasuk;
        this.ambilMK = new MataKuliah24[maxMK];
        this.jumlahMK = 0;
    }

    public void tambahMataKuliah(MataKuliah24 mk) {
        if (jumlahMK < ambilMK.length) {
            ambilMK[jumlahMK] = mk;
            jumlahMK++;
        } else {
            System.out.println("Matkul sudah penuh");
        }
    }

    public int hitungTotalSKS() {
        int total = 0;
        for (int i = 0; i < jumlahMK; i++) {
            total += ambilMK[i].sks;
        }
        return total;
    }

    public void tampilkanInfo() {
        System.out.println("\n===== DATA MAHASISWA =====");
        System.out.println("NIM         = " + nim);
        System.out.println("Nama        = " + nama);
        System.out.println("Tahun Masuk = " + tahunMasuk);
        System.out.println("Mata Kuliah Diambil =");

        for (int i = 0; i < jumlahMK; i++) {
            System.out.println("- " + ambilMK[i].namaMK 
                               + " (" + ambilMK[i].sks + " SKS)");
        }

        System.out.println("Total SKS   = " + hitungTotalSKS());
    }
}