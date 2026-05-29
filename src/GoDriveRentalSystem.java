import java.util.ArrayList;
public class GoDriveRentalSystem {
    private ArrayList <Kendaraan> daftarKendaraan;

    public GoDriveRentalSystem () {
        daftarKendaraan = new ArrayList<>();
    }

    public void tambahKendaraan (Kendaraan k){
        daftarKendaraan.add(k);
        System.out.println("[INFO] Kendaraan berhasil ditambahkan: " + k.getNamaKendaraan() + " (" + k.getKodeKendaraan() + ")");
    }

    public void inisialisasiKendaraan(Kendaraan k) {
    daftarKendaraan.add(k);
}

    public void tampilkanDaftarKendaraan () {
        if (daftarKendaraan.isEmpty()) {
            System.out.println("Belum ada armada kendaraan terdaftar.");
            return;
        }
        System.out.println("\n=== DAFTAR ARMADA GO DRIVE ===");
       for (int i = 0; i < daftarKendaraan.size(); i++) {
            daftarKendaraan.get(i).tampilInfo(i + 1);
        }
        System.out.println("");
    }

    public void sewaKendaraan(String kode, int lamaSewa, boolean isVIP) throws KendaraanTidakTersediaException {
    Kendaraan kendaraan = cariKendaraan(kode);

    if (kendaraan == null || !kendaraan.IsTersedia()) {
        throw new KendaraanTidakTersediaException("Kendaraan dengan kode " + kode + " gagal disewa. Alasan: Kendaraan sedang disewa atau tidak ditemukan!");
    }
    double biayaDasarHarian = kendaraan.hitungBiayaDasar(lamaSewa);
    double biayaTambahan = 0;
    String labelTambahan = "";
    if (kendaraan instanceof Mobil) {
        Mobil m = (Mobil) kendaraan;
        biayaTambahan = m.getBiayaTambahanKursi();
        labelTambahan = "Tambahan Kursi (>5)";
    } else if (kendaraan instanceof Motor) {
        Motor m = (Motor) kendaraan;
        biayaTambahan = m.getBiayaTambahanAsuransi(lamaSewa);
        labelTambahan = "Tambahan Asuransi Matik";
    }

    double subTotal = biayaDasarHarian + biayaTambahan;
    double diskonVIP = 0;
    double diskonDurasi = 0;

    if (isVIP) {
        diskonVIP = 0.10 * subTotal;
    }
    if (lamaSewa > 7) {
        diskonDurasi = 0.05 * subTotal;
    }

    double totalBiayaAkhir = subTotal - diskonVIP - diskonDurasi;
    kendaraan.setTersedia(false);
    System.out.println("=== TRANSAKSI SEWA GODRIVE ===");
    System.out.println("Kendaraan Berhasil Disewa!");
    System.out.printf("Unit                    : %s (%s)\n", kendaraan.getNamaKendaraan(), kendaraan.getKodeKendaraan());
    System.out.printf("Lama Sewa               : %d hari\n", lamaSewa);
    System.out.printf("Biaya Dasar Harian      : Rp %,.0f\n", biayaDasarHarian);
    
    if (biayaTambahan > 0) {
        System.out.printf("%-24s: Rp %,.0f\n", labelTambahan, biayaTambahan);
    }
    if (isVIP) {
        System.out.printf("Diskon Member VIP (10%%) : -Rp %,.0f\n", diskonVIP);
    }
    if (lamaSewa > 7) {
        System.out.printf("Diskon Sewa >7 Hari (5%%): -Rp %,.0f\n", diskonDurasi);
    }
    
    System.out.println("------------------------------------------------");
    System.out.printf("TOTAL BIAYA AKHIR: Rp %,.0f\n", totalBiayaAkhir);
}

    public void kembalikanKendaraan(String kode){
        Kendaraan kendaraan = cariKendaraan(kode);
        if (kendaraan == null) {
            System.out.println("[ERROR] Kendaraan dengan kode " + kode + " tidak ditemukan.");
            return ;
        }
        if (kendaraan.IsTersedia()) {
            System.out.println("[INFO] Kendaraan sudah ada di garasi (tidak sedang disewa).");
            return;
        }
        kendaraan.setTersedia(true);
        System.out.println("[INFO] Kendaraan " + kendaraan.getNamaKendaraan() + " (" + kode + ") berhasil dikembalikan. Status: Tersedia.");

    }

    private Kendaraan cariKendaraan(String kode) {
        for (Kendaraan k : daftarKendaraan) {
            if (k.getKodeKendaraan().equalsIgnoreCase(kode)) {
                return k;
            }
        }
        return null;
    }
}
