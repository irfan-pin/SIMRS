package id.simrs.model;
import java.time.LocalDateTime;
public class JanjiTemu {
    private final String kodeJanji;
    private final Pasien pasien;
    private final Dokter dokter;
    private LocalDateTime waktu;
    private String status;
    public JanjiTemu(String kode, Pasien pasien, Dokter dokter, LocalDateTime waktu) {
        if (kode == null || kode.isBlank() || pasien == null || dokter == null || waktu == null)
            throw new IllegalArgumentException("Data janji temu wajib lengkap.");
        this.kodeJanji=kode; this.pasien=pasien; this.dokter=dokter; this.waktu=waktu; this.status="TERJADWAL";
    }
    public String getKodeJanji() { return kodeJanji; }
    public Pasien getPasien() { return pasien; }
    public Dokter getDokter() { return dokter; }
    public String getStatus() { return status; }
    public void ubahStatus(String status) {
        if (status == null || status.isBlank()) throw new IllegalArgumentException("Status wajib diisi.");
        this.status = status;
    }
    public LocalDateTime getWaktu() { return waktu; }
}
