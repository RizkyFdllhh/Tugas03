package Tugas2;

public class MotorSport extends Kendaraan {
    // ========== 2 ATRIBUT TAMBAHAN ==========
    private int topSpeed;
    private String jenisMesin;

    // Constructor turunan (lengkap dengan id)
    public MotorSport(int id, String merek, String tipe, int cc, int tahun, int topSpeed, String jenisMesin) {
        super(id, merek, tipe, cc, tahun);
        this.topSpeed = topSpeed;
        this.jenisMesin = jenisMesin;
    }

    // Constructor turunan (tanpa id)
    public MotorSport(String merek, String tipe, int cc, int tahun, int topSpeed, String jenisMesin) {
        super(merek, tipe, cc, tahun);
        this.topSpeed = topSpeed;
        this.jenisMesin = jenisMesin;
    }

    // Getter & Setter
    public int getTopSpeed() { return topSpeed; }
    public void setTopSpeed(int topSpeed) { this.topSpeed = topSpeed; }
    public String getJenisMesin() { return jenisMesin; }
    public void setJenisMesin(String jenisMesin) { this.jenisMesin = jenisMesin; }

    // ========== METHOD TAMBAHAN 1 (void) ==========
    public void nyalakanTurbo() {
        System.out.println("🔧 Turbo aktif! " + getMerek() + " " + getTipe() + " melesat hingga " + topSpeed + " km/h.");
    }

    // ========== METHOD TAMBAHAN 2 (dengan nilai balik) ==========
    public String getInfoSport() {
        return super.getInfo() + " | TopSpeed: " + topSpeed + " km/h | Mesin: " + jenisMesin;
    }

    // Override method void dari induk
    @Override
    public void tampilkanSpesifikasi() {
        super.tampilkanSpesifikasi();
        System.out.println("Top Speed  : " + topSpeed + " km/h");
        System.out.println("Jenis Mesin: " + jenisMesin);
    }
}