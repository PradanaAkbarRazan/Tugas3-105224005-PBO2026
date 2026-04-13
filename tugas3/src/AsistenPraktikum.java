class AsistenPraktikum extends Mahasiswa {
    private String mataKuliahPraktikum;
    private double honor;

    public AsistenPraktikum(String nama, int umur, String nim, double ipk, String mk, double honor) {
        super(nama, umur, nim, ipk); // Mengambil data dari Mahasiswa
        this.mataKuliahPraktikum = mk;
        this.honor = honor;
    }

    public String getMataKuliahPraktikum() { return mataKuliahPraktikum; }
    public void setMataKuliahPraktikum(String mk) { this.mataKuliahPraktikum = mk; }

    public double getHonor() { return honor; }
    public void setHonor(double honor) { this.honor = honor; }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo(); // Menampilkan info Mahasiswa
        System.out.println("Asisten MK: " + mataKuliahPraktikum);
        System.out.println("Honor: Rp" + honor);
        System.out.println("Status: Asisten Praktikum");
    }
}
