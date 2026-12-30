package id.simrs.model;
import id.simrs.capability.DapatDijadwalkan;
import java.time.LocalDateTime;
public class Perawat extends Pengguna implements DapatDijadwalkan {
    private String unitKerja;
    private LocalDateTime jadwalMulai, jadwalSelesai;
    public Perawat(String id, String nama, String telepon, String unitKerja) {
        super(id,nama,telepon);
        if (unitKerja == null || unitKerja.isBlank()) throw new IllegalArgumentException("Unit kerja wajib diisi.");
        this.unitKerja = unitKerja;
    }
    public String getUnitKerja() { return unitKerja; }
    @Override public String getPeran() { return "PERAWAT"; }
    @Override public void aturJadwal(LocalDateTime mulai, LocalDateTime selesai) {
        if (mulai == null || selesai == null || !selesai.isAfter(mulai)) throw new IllegalArgumentException("Rentang jadwal tidak valid.");
        this.jadwalMulai = mulai; this.jadwalSelesai = selesai;
    }
    public boolean tersediaPada(LocalDateTime w) {
        return jadwalMulai != null && !w.toLocalTime().isBefore(jadwalMulai.toLocalTime()) && w.toLocalTime().isBefore(jadwalSelesai.toLocalTime());
    }
    public String getJamKerja() { return jadwalMulai == null ? "-" : jadwalMulai.toLocalTime() + " - " + jadwalSelesai.toLocalTime(); }
    @Override public void batalkanJadwal() { this.jadwalMulai = null; this.jadwalSelesai = null; }
}
