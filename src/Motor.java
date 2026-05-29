public class Motor extends Kendaraan {
    private String jenisTransmisi;

    public Motor (String kode, String nama, double hargaSewa, String jenisTransmisi){
        super(kode, nama, hargaSewa);
        this.jenisTransmisi = jenisTransmisi;
    }

    public String getJenisTransmisi(){
        return this.jenisTransmisi;
    }

    public void setJenisTransmisi(String a){
        this.jenisTransmisi = a;
    }

    @Override
    public void tampilInfo(int nomor) {
        System.out.printf("%d. [MOTOR] Kode: %-6s | Nama: %-20s | Transmisi: %-5s | Tarif: Rp%,-11.0f/hari | Status: %s\n",
            nomor, 
            getKodeKendaraan(), 
            getNamaKendaraan(), 
            jenisTransmisi, 
            getHargaSewaPerHari(), 
            (IsTersedia() ? "Tersedia" : "Disewa")); }

    @Override
    public double hitungBiayaDasar (int lamaSewa){
        return lamaSewa * getHargaSewaPerHari();
    }

    public double getBiayaTambahanAsuransi(int lamaSewa) {
    if (getJenisTransmisi().equalsIgnoreCase("Matik")) {
        return 10000 * lamaSewa;
    }
    return 0;
}
}
