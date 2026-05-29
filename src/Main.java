import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GoDriveRentalSystem rentalSystem = new GoDriveRentalSystem();
        Scanner input = new Scanner(System.in);
        int menu = 0;

        rentalSystem.inisialisasiKendaraan(new Mobil("MBL01", "Toyota Avanza", 350000, 7));
        rentalSystem.inisialisasiKendaraan(new Mobil("MBL02", "Daihatsu Sigra", 300000, 7));
        rentalSystem.inisialisasiKendaraan(new Mobil("MBL03", "Honda Brio", 280000, 5));
        rentalSystem.inisialisasiKendaraan(new Motor("MTR01", "Honda Vario", 80000, "Matik"));
        rentalSystem.inisialisasiKendaraan(new Motor("MTR02", "Yamaha NMAX", 100000, "Matik"));
        rentalSystem.inisialisasiKendaraan(new Motor("MTR03", "Kawasaki KLX", 90000, "Manual"));

        do {
            System.out.println("\n====== MENU GO DRIVE RENTAL SYSTEM ======");
            System.out.println("1. Tambah Kendaraan");
            System.out.println("2. Tampilkan Daftar Armada");
            System.out.println("3. Sewa Kendaraan");
            System.out.println("4. Kembalikan Kendaraan");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            
            try {
                menu = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Masukkan input angka yang valid!");
                continue;
            }

            switch (menu) {
                case 1:
                    System.out.print("Masukkan jenis kendaraan (mobil/motor): ");
                    String jenis = input.nextLine();
                    System.out.print("Masukkan kode kendaraan: ");
                    String kode = input.nextLine();
                    System.out.print("Masukkan nama kendaraan: ");
                    String nama = input.nextLine();
                    System.out.print("Masukkan harga sewa per hari: ");
                    double harga = input.nextDouble();

                    if (jenis.equals("mobil")) {
                        System.out.print("Masukkan Jumlah Kursi: ");
                        int kursi = input.nextInt();
                        input.nextLine();
                        rentalSystem.tambahKendaraan(new Mobil(kode, nama, harga, kursi));
                    } else if (jenis.equals("motor")) {
                        System.out.print("Masukkan Jenis Transmisi (Matik/Manual): ");
                        String transmisi = input.nextLine();
                        rentalSystem.tambahKendaraan(new Motor(kode, nama, harga, transmisi));
                    } else {
                        System.out.println("[ERROR] Pilihan jenis kendaraan salah.");
                    }
                    break;

                case 2:
                    rentalSystem.tampilkanDaftarKendaraan();
                    break;

                case 3:
                    System.out.println("\n--- Form Penyewaan ---");
                    System.out.print("Masukkan kode kendaraan yang ingin disewa: ");
                    String kodeSewa = input.nextLine();
                    System.out.print("Masukkan durasi sewa (dalam hari): ");
                    int durasi = Integer.parseInt(input.nextLine());
                    System.out.print("Apakah Anda Member VIP? (y/n): ");
                    String vipInput = input.nextLine();
                    boolean isVIP = vipInput.equalsIgnoreCase("y");

                    try {
                        rentalSystem.sewaKendaraan(kodeSewa, durasi, isVIP);
                    } catch (KendaraanTidakTersediaException e) {
                        System.err.println(e.getMessage());
                        e.printStackTrace();
                    }
                    break;

                case 4:
                    System.out.println("\n--- Form Pengembalian ---");
                    System.out.print("Masukkan kode kendaraan yang ingin dikembalikan: ");
                    String kodeKembali = input.nextLine();
                    rentalSystem.kembalikanKendaraan(kodeKembali);
                    break;

                case 5:
                    System.out.println("Terima kasih telah menggunakan Go Drive Rental System!");
                    break;

                default:
                    System.out.println("[ERROR] Pilihan menu tidak tersedia.");
            }
        } while (menu != 5);

        input.close();
    }
}