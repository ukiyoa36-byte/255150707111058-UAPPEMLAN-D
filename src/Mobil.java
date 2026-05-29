public class Mobil extends Kendaraan {
    private int jumlahKursi;

    public Mobil(String kode, String nama, double hargaSewa, int jumlahKursi){
        super (kode,nama,hargaSewa);
        this.jumlahKursi = jumlahKursi;
    }

    public int getJumlahKursi (){
        return this.jumlahKursi;
    }

    public void setjumlahKursi(int jumlah){
        this.jumlahKursi = jumlah;
    }

    @Override
    public void tampilInfo(int nomor) {
        System.out.printf("%d. [MOBIL] Kode: %-6s | Nama: %-20s | Kursi: %-3d | Tarif: Rp%,-11.0f/hari | Status: %s\n",
            nomor, 
            getKodeKendaraan(), 
            getNamaKendaraan(), 
            jumlahKursi, 
            getHargaSewaPerHari(), 
            (IsTersedia() ? "Tersedia" : "Disewa"));
    }

    @Override
    public double hitungBiayaDasar (int lamaSewa){
        return lamaSewa * getHargaSewaPerHari();
    }
    public double getBiayaTambahanKursi() {
    if (getJumlahKursi() > 5) {
            return 50000;
        }
        return 0;
    }

}
