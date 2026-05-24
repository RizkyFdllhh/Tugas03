package Tugas2;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("========== 1. Constructor 1 (default) ==========");
        Kendaraan k1 = new Kendaraan();
        k1.setMerek("Honda");
        k1.setTipe("CBR150R");
        k1.setCc(150);
        k1.setTahun(2022);
        k1.create(); // CREATE

        System.out.println("\n========== 2. Constructor 2 (dengan id) ==========");
        Kendaraan k2 = new Kendaraan(0, "Yamaha", "NMAX", 155, 2023);
        k2.create();

        System.out.println("\n========== 3. Constructor 3 (tanpa id) ==========");
        Kendaraan k3 = new Kendaraan("Suzuki", "GSX-R150", 150, 2021);
        k3.create();

        System.out.println("\n========== READ (method dengan nilai balik) ==========");
        List<Kendaraan> semua = Kendaraan.readAll();
        for (Kendaraan k : semua) {
            System.out.println(k.getInfo());
        }

        System.out.println("\n========== UPDATE (ubah cc k1 dari 150 menjadi 160) ==========");
        k1.setCc(160);
        k1.update();

        System.out.println("\n========== Data setelah UPDATE ==========");
        semua = Kendaraan.readAll();
        for (Kendaraan k : semua) {
            k.tampilkanSpesifikasi(); // method void
            System.out.println("---");
        }

        System.out.println("\n========== DELETE (hapus k3) ==========");
        k3.delete();

        System.out.println("\n========== Data setelah DELETE ==========");
        semua = Kendaraan.readAll();
        for (Kendaraan k : semua) {
            System.out.println(k.getInfo());
        }

        // ========== TURUNAN ==========
        System.out.println("\n\n========== TURUNAN MotorSport ==========");
        MotorSport ms1 = new MotorSport("Kawasaki", "Ninja 250", 250, 2024, 180, "Parallel-Twin");
        ms1.create();
        System.out.println("\n--- Menjalankan method turunan ---");
        ms1.tampilkanSpesifikasi();      // override void
        ms1.nyalakanTurbo();              // method tambahan void
        System.out.println(ms1.getInfoSport()); // method tambahan return

        System.out.println("\n--- Objek MotorSport dengan constructor lengkap ---");
        MotorSport ms2 = new MotorSport(99, "Ducati", "Panigale V4", 1100, 2023, 299, "V4");
        ms2.tampilkanSpesifikasi();
        ms2.nyalakanTurbo();
    }
}