package id.simrs.model;
import java.time.LocalDate;
public class RekamMedis {
    private final String kodeRekamMedis;
    private final Pasien pasien;
    private String diagnosis;
    private LocalDate tanggalPemeriksaan;
    public RekamMedis(String kode, Pasien pasien, String diagnosis, LocalDate tanggal) {
        if (kode == null || kode.isBlank() || pasien == null) throw new IllegalArgumentException("Identitas rekam medis wajib lengkap.");
        this.kodeRekamMedis = kode; this.pasien = pasien; this.diagnosis = diagnosis; this.tanggalPemeriksaan = tanggal;
    }
    public String getKodeRekamMedis() { return kodeRekamMedis; }
    public Pasien getPasien() { return pasien; }
    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) {
        if (diagnosis == null || diagnosis.isBlank()) throw new IllegalArgumentException("Diagnosis wajib diisi.");
        this.diagnosis = diagnosis;
    }
    public LocalDate getTanggalPemeriksaan() { return tanggalPemeriksaan; }
}
