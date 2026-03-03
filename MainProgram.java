import java.util.Scanner;

public class MainProgram {
    public static void main(String[] args) {

        Scanner momenKetika = new Scanner(System.in);

        MataKuliah24[] daftarMK = null;
        Mahasiswa24 mhs = null;
        int jumlahMK = 0;

        int choosing;

        do {
            System.out.println("\n===== MENU UTAMA =====");
            System.out.println("1. Kelola Mata Kuliah");
            System.out.println("2. Kelola Mahasiswa");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu = ");
            choosing = momenKetika.nextInt();
            momenKetika.nextLine();

            switch (choosing) {

                case 1:
                    int menuMK;
                    do {
                        System.out.println("\n--- MENU MATA KULIAH ---");
                        System.out.println("1. Input Mata Kuliah");
                        System.out.println("2. Tampilkan Semua MK");
                        System.out.println("3. Ubah Nama MK");
                        System.out.println("4. Ubah SKS MK");
                        System.out.println("5. Kembali");
                        System.out.print("Pilih = ");
                        menuMK = momenKetika.nextInt();
                        momenKetika.nextLine();

                        switch (menuMK) {
                            case 1:
                                System.out.print("Jumlah MK = ");
                                jumlahMK = momenKetika.nextInt();
                                momenKetika.nextLine();

                                daftarMK = new MataKuliah24[jumlahMK];

                                for (int i = 0; i < jumlahMK; i++) {
                                    System.out.println("MK ke-" + (i + 1));
                                    System.out.print("Kode = ");
                                    String kode = momenKetika.nextLine();
                                    System.out.print("Nama = ");
                                    String nama = momenKetika.nextLine();
                                    System.out.print("SKS  = ");
                                    int sks = momenKetika.nextInt();
                                    momenKetika.nextLine();

                                    daftarMK[i] = new MataKuliah24(kode, nama, sks);
                                }
                                break;

                            case 2:
                                if (daftarMK == null) {
                                    System.out.println("Belum ada data MK.");
                                } else {
                                    for (int i = 0; i < jumlahMK; i++) {
                                        System.out.print(i + ". ");
                                        daftarMK[i].tampilkanInfo();
                                    }
                                }
                                break;

                            case 3:
                                System.out.print("Pilih index MK = ");
                                int idxNama = momenKetika.nextInt();
                                momenKetika.nextLine();
                                System.out.print("Nama baru = ");
                                String namaBaru = momenKetika.nextLine();
                                daftarMK[idxNama].ubahNamaMK(namaBaru);
                                break;

                            case 4:
                                System.out.print("Pilih index MK = ");
                                int idxSKS = momenKetika.nextInt();
                                System.out.print("SKS baru = ");
                                int sksBaru = momenKetika.nextInt();
                                daftarMK[idxSKS].ubahSKS(sksBaru);
                                break;
                        }

                    } while (menuMK != 5);
                    break;

                case 2:
                    int menuMhs;
                    do {
                        System.out.println("\n--- MENU MAHASISWA ---");
                        System.out.println("1. Input Mahasiswa");
                        System.out.println("2. Tambah MK ke Mahasiswa");
                        System.out.println("3. Tampilkan Info Mahasiswa");
                        System.out.println("4. Kembali");
                        System.out.print("Pilih = ");
                        menuMhs = momenKetika.nextInt();
                        momenKetika.nextLine();

                        switch (menuMhs) {
                            case 1:
                                System.out.print("NIM = ");
                                String nim = momenKetika.nextLine();
                                System.out.print("Nama = ");
                                String nama = momenKetika.nextLine();
                                System.out.print("Tahun Masuk = ");
                                int tahun = momenKetika.nextInt();
                                momenKetika.nextLine();

                                mhs = new Mahasiswa24(nim, nama, tahun, jumlahMK);
                                break;

                            case 2:
                                if (mhs == null || daftarMK == null) {
                                    System.out.println("Input MK & Mahasiswa dulu!");
                                } else {
                                    System.out.print("Pilih index MK = ");
                                    int idx = momenKetika.nextInt();
                                    mhs.tambahMataKuliah(daftarMK[idx]);
                                }
                                break;

                            case 3:
                                if (mhs != null) {
                                    mhs.tampilkanInfo();
                                } else {
                                    System.out.println("Belum ada data mahasiswa.");
                                }
                                break;
                        }

                    } while (menuMhs != 4);
                    break;

                case 3:
                    System.out.println("Program selesai.");
                    break;
            }

        } while (choosing != 3);

    }
}