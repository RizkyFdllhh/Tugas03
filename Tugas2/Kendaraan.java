package Tugas2;

import java.util.ArrayList;
import java.util.List;

public class Kendaraan {
    // ========== 5 ATRIBUT ==========
    private int id;
    private String merek;
    private String tipe;
    private int cc;
    private int tahun;

    // ========== SIMULASI DATABASE (ARRAYLIST) ==========
    private static List<Kendaraan> database = new ArrayList<>();
    private static int idCounter = 1;

    // ========== 3 CONSTRUCTOR ==========
    // Constructor 1: default
    public Kendaraan() {
        this.merek = "Tidak diketahui";
        this.tipe = "Tidak diketahui";
        this.cc = 0;
        this.tahun = 0;
    }

    // Constructor 2: dengan id
    public Kendaraan(int id, String merek, String tipe, int cc, int tahun) {
        this.id = id;
        this.merek = merek;
        this.tipe = tipe;
        this.cc = cc;
        this.tahun = tahun;
    }

    // Constructor 3: tanpa id (id akan di-generate saat create)
    public Kendaraan(String merek, String tipe, int cc, int tahun) {
        this.merek = merek;
        this.tipe = tipe;
        this.cc = cc;
        this.tahun = tahun;
    }

    // ========== GETTER & SETTER ==========
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getMerek() { return merek; }
    public void setMerek(String merek) { this.merek = merek; }
    public String getTipe() { return tipe; }
    public void setTipe(String tipe) { this.tipe = tipe; }
    public int getCc() { return cc; }
    public void setCc(int cc) { this.cc = cc; }
    public int getTahun() { return tahun; }
    public void setTahun(int tahun) { this.tahun = tahun; }

    // ========== METHOD TANPA NILAI BALIK (VOID) ==========
    public void tampilkanSpesifikasi() {
        System.out.println("ID    : " + id);
        System.out.println("Merek : " + merek);
        System.out.println("Tipe  : " + tipe);
        System.out.println("CC    : " + cc);
        System.out.println("Tahun : " + tahun);
    }

    // ========== METHOD DENGAN NILAI BALIK (RETURN STRING) ==========
    public String getInfo() {
        return "ID: " + id + " | " + merek + " " + tipe + " | " + cc + "cc | Tahun " + tahun;
    }

    // ========== CRUD DENGAN SQL (simulasi pakai ArrayList) ==========
    // CREATE
    public boolean create() {
        String sql = "INSERT INTO kendaraan (merek, tipe, cc, tahun) VALUES ('"
                + this.merek + "', '" + this.tipe + "', " + this.cc + ", " + this.tahun + ");";
        System.out.println("[SQL] " + sql);
        this.id = idCounter++;
        database.add(this);
        System.out.println("=> Data tersimpan (ID: " + this.id + ")");
        return true;
    }

    // READ (semua)
    public static List<Kendaraan> readAll() {
        String sql = "SELECT * FROM kendaraan;";
        System.out.println("[SQL] " + sql);
        return new ArrayList<>(database);
    }

    // UPDATE
    public boolean update() {
        String sql = "UPDATE kendaraan SET merek='" + this.merek + "', tipe='" + this.tipe
                + "', cc=" + this.cc + ", tahun=" + this.tahun + " WHERE id=" + this.id + ";";
        System.out.println("[SQL] " + sql);
        for (int i = 0; i < database.size(); i++) {
            if (database.get(i).getId() == this.id) {
                database.set(i, this);
                System.out.println("=> Data ID " + this.id + " berhasil diupdate.");
                return true;
            }
        }
        System.out.println("=> Data ID " + this.id + " tidak ditemukan.");
        return false;
    }

    // DELETE
    public boolean delete() {
        String sql = "DELETE FROM kendaraan WHERE id=" + this.id + ";";
        System.out.println("[SQL] " + sql);
        for (int i = 0; i < database.size(); i++) {
            if (database.get(i).getId() == this.id) {
                database.remove(i);
                System.out.println("=> Data ID " + this.id + " berhasil dihapus.");
                return true;
            }
        }
        System.out.println("=> Data ID " + this.id + " tidak ditemukan.");
        return false;
    }
}