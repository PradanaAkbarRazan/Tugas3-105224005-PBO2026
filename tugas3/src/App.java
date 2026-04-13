public class App {
    public static void main(String[] args) {
        System.out.println("DATA SIVITAS AKADEMIKA BINA BANGSA\n");

        // Membuat objek Dosen
        Dosen dosen1 = new Dosen("Dr. Budi Santoso", 45, "12345678");
        dosen1.tampilkanInfo();
       
        // Membuat objek Mahasiswa
        Mahasiswa mhs1 = new Mahasiswa("Siti Aminah", 20, "22010101", 3.85);
        mhs1.tampilkanInfo();
       

        // Membuat objek Asisten Praktikum
        AsistenPraktikum asprak1 = new AsistenPraktikum("Andi Wijaya", 21, "21010202", 3.90, "Pemrograman Java", 500000);
        asprak1.tampilkanInfo();
    }
}

