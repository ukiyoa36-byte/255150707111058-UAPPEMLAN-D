public abstract class Kendaraan {
   private String kodeKendaraan;
   private String namaKendaraan;
   private double hargaSewaPerhari;
   private boolean isTersedia;

   public Kendaraan (String kode, String nama, double hargaSewa){
    this.kodeKendaraan = kode;
    this.namaKendaraan = nama;
    this.hargaSewaPerhari = hargaSewa;
    this.isTersedia = true;
   }

   public String getKodeKendaraan(){
    return this.kodeKendaraan;
   }

   public void setKodeKendaraan (String a){
    this.kodeKendaraan = a;
   }

   public String getNamaKendaraan (){
    return this.namaKendaraan;
   }

   public void setnamaKendaraan(String b){
    this.kodeKendaraan = b;
   }

   public double getHargaSewaPerHari(){
    return this.hargaSewaPerhari;
   }

   public void setHargaSewaPerHari(double c){
    this.hargaSewaPerhari = c;
   }

   public boolean IsTersedia (){
    return this.isTersedia;
   }

   public void setTersedia (boolean a){
    this.isTersedia = a;
   }

   public abstract void tampilInfo(int nomor);
   public abstract double hitungBiayaDasar(int lamaSewa);

}
