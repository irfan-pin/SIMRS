package id.simrs.model;
import id.simrs.capability.DapatDijadwalkan;
import java.time.LocalDateTime;
public class Dokter extends Pengguna implements DapatDijadwalkan {
    private String spesialisasi;
    private LocalDateTime jadwalMulai, jadwalSelesai;
    public Dokter(String id, String nama, String telepon, String spesialisasi) {
        super(id,nama,telepon);
        if (spesialisasi == null || spesialisasi.isBlank()) throw new IllegalArgumentException("Spesialisasi wajib diisi.");
        this.spesialisasi = spesialisasi;
    }
    public String getSpesialisasi() { return spesialisasi; }
    @Override public String getPeran() { return "DOKTER"; }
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
