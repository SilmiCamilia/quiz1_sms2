public class MataKuliah24 {
    String kodeMK;
    String namaMK;
    int sks;

    public MataKuliah24(String kodeMK, String namaMK, int sks) {
        this.kodeMK = kodeMK;
        this.namaMK = namaMK;
        this.sks = sks;
    }

    public void tampilkanInfo() {
        System.out.println("Kode MK = " + kodeMK);
        System.out.println("Nama MK = " + namaMK);
        System.out.println("SKS     = " + sks);
    }

    public void ubahNamaMK(String namaMKBaru) {
        this.namaMK = namaMKBaru;
    }

    public void ubahSKS(int sksBaru) {
        if (sksBaru >= 2) {
            this.sks = sksBaru;
        } else {
            System.out.println("SKS tidak boleh kurang dari 2");
        }
    }
}