/**
 *
 * @author Sasa
 */

import java.util.Scanner;

abstract class Penumpang {
    protected String nama;
    protected int umur;
    protected double hargaTiket;
    
    // Constructor
    public Penumpang(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
        this.hargaTiket = 100000; // harga dasar
    }
    
    // Abstract method untuk menghitung harga tiket
    public abstract double hitungHargaTiket();
    
    // Method overloading untuk tampilkanData
    public void tampilkanData() {
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);
        System.out.println("Harga Tiket: Rp " + hargaTiket);
    }
    
    // Overloaded method
    public void tampilkanData(boolean detail) {
        tampilkanData();
        if (detail) {
            System.out.println("Jenis Penumpang: " + this.getClass().getSimpleName());
        }
    }
    
    // Getter dan Setter
    public String getNama() {
        return nama;
    }
    
    public int getUmur() {
        return umur;
    }
    
    public double getHargaTiket() {
        return hargaTiket;
    }
    
    public void setHargaTiket(double hargaTiket) {
        this.hargaTiket = hargaTiket;
    }
}

class PenumpangReguler extends Penumpang {
    
    public PenumpangReguler(String nama, int umur) {
        super(nama, umur);
    }
    
    // Overriding method hitungHargaTiket
    @Override
    public double hitungHargaTiket() {
        double harga = 100000; // harga dasar
        
        // Diskon untuk anak-anak (umur < 12)
        if (umur < 12) {
            harga *= 0.7; // diskon 30%
        }
        // Diskon untuk lansia (umur > 60)
        else if (umur > 60) {
            harga *= 0.8; // diskon 20%
        }
        
        this.setHargaTiket(harga);
        return harga;
    }
    
    // Overriding method tampilkanData
    @Override
    public void tampilkanData() {
        System.out.println("\n=== DATA PENUMPANG REGULER ===");
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);
        System.out.println("Harga Tiket: Rp " + String.format("%,.2f", hargaTiket));
        System.out.println("Status: Reguler");
    }
}

class PenumpangVIP extends Penumpang {
    private String nomorKursi;
    private double biayaTambahan;
    
    public PenumpangVIP(String nama, int umur, String nomorKursi) {
        super(nama, umur);
        this.nomorKursi = nomorKursi;
        this.biayaTambahan = 50000; // biaya tambahan untuk VIP
    }
    
    // Overriding method hitungHargaTiket
    @Override
    public double hitungHargaTiket() {
        double harga = 150000; // harga dasar VIP
        
        // Tambahan biaya VIP
        harga += biayaTambahan;
        
        // Diskon untuk anak-anak (umur < 12)
        if (umur < 12) {
            harga *= 0.7; // diskon 30%
        }
        // Diskon untuk lansia (umur > 60)
        else if (umur > 60) {
            harga *= 0.8; // diskon 20%
        }
        
        this.setHargaTiket(harga);
        return harga;
    }
    
    // Overriding method tampilkanData
    @Override
    public void tampilkanData() {
        System.out.println("\n=== DATA PENUMPANG VIP ===");
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);
        System.out.println("Nomor Kursi: " + nomorKursi);
        System.out.println("Harga Tiket: Rp " + String.format("%,.2f", hargaTiket));
        System.out.println("Status: VIP");
        System.out.println("Fasilitas: Akses lounge, Makanan gratis");
    }
    
    // Overloading method tampilkanData
    public void tampilkanData(boolean includeDetail) {
        tampilkanData();
        if (includeDetail) {
            System.out.println("Biaya Tambahan VIP: Rp " + String.format("%,.2f", biayaTambahan));
        }
    }
    
    // Getter dan Setter tambahan
    public String getNomorKursi() {
        return nomorKursi;
    }
    
    public void setNomorKursi(String nomorKursi) {
        this.nomorKursi = nomorKursi;
    }
}


// MAIN CLASS
public class SistemTiketPenumpang {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=====================================");
        System.out.println("     SISTEM PEMESANAN TIKET BUS");
        System.out.println("=====================================");
        System.out.println("1. Penumpang Reguler");
        System.out.println("2. Penumpang VIP");
        System.out.print("Pilih jenis penumpang (1/2): ");
        int pilihan = scanner.nextInt();
        scanner.nextLine(); // konsumsi newline
        
        System.out.println("\n--- INPUT DATA PENUMPANG ---");
        System.out.print("Masukkan Nama: ");
        String nama = scanner.nextLine();
        
        System.out.print("Masukkan Umur: ");
        int umur = scanner.nextInt();
        scanner.nextLine(); // konsumsi newline
        
        Penumpang penumpang;
        
        if (pilihan == 1) {
            // Membuat objek PenumpangReguler
            penumpang = new PenumpangReguler(nama, umur);
            System.out.println("\n✓ Penumpang Reguler berhasil dibuat!");
        } else {
            System.out.print("Masukkan Nomor Kursi VIP: ");
            String nomorKursi = scanner.nextLine();
            // Membuat objek PenumpangVIP
            penumpang = new PenumpangVIP(nama, umur, nomorKursi);
            System.out.println("\n✓ Penumpang VIP berhasil dibuat!");
        }
        
        // Hitung harga tiket
        double harga = penumpang.hitungHargaTiket();
        
        // Tampilkan data
        System.out.println("\n=====================================");
        System.out.println("       HASIL PERHITUNGAN TIKET");
        System.out.println("=====================================");
        penumpang.tampilkanData();
        
        // Demonstrasi polimorfisme
        System.out.println("\n=====================================");
        System.out.println("     DEMONSTRASI POLIMORFISME");
        System.out.println("=====================================");
        System.out.println("Memanggil method melalui polimorfisme:");
        tampilkanDataPolimorfisme(penumpang);
        
        // Demonstrasi abstract class
        System.out.println("\n=====================================");
        System.out.println("     DEMONSTRASI ABSTRACT CLASS");
        System.out.println("=====================================");
        System.out.println("Jenis penumpang: " + penumpang.getClass().getSimpleName());
        System.out.println("Harga tiket yang dihitung: Rp " + String.format("%,.2f", harga));
        
        // Bonus: Menampilkan semua data dengan detail
        System.out.println("\n=====================================");
        System.out.println("       DATA LENGKAP PENUMPANG");
        System.out.println("=====================================");
        penumpang.tampilkanData(true);
        
        // Jika VIP, tampilkan dengan overloading
        if (penumpang instanceof PenumpangVIP) {
            PenumpangVIP vip = (PenumpangVIP) penumpang;
            System.out.println("\n[Dengan method overloading]:");
            vip.tampilkanData(true);
        }
        
        System.out.println("\n=====================================");
        System.out.println("        TERIMA KASIH");
        System.out.println("=====================================");
        
        scanner.close();
    }
    
    // Method untuk mendemonstrasikan polimorfisme
    public static void tampilkanDataPolimorfisme(Penumpang penumpang) {
        // Polymorphic call - method yang dipanggil tergantung objek sebenarnya
        penumpang.tampilkanData();
        
        // Menunjukkan bahwa ini adalah objek dari subclass
        System.out.println("\nObjek aktual: " + penumpang.getClass().getSimpleName());
        System.out.println("Digunakan melalui referensi tipe Penumpang (abstrak)");
    }
}