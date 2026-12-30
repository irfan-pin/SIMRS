package id.simrs.model;
import java.util.ArrayList;
import java.util.List;
public class Resep {
    private final String kodeResep;
    private final Pasien pasien;
    private final Dokter dokter;
    private final List<String> daftarObat;
    public Resep(String kode, Pasien pasien, Dokter dokter) {
        if (kode == null || kode.isBlank() || pasien == null || dokter == null) throw new IllegalArgumentException("Data resep wajib lengkap.");
        this.kodeResep=kode; this.pasien=pasien; this.dokter=dokter; this.daftarObat=new ArrayList<>();
    }
    public String getKodeResep() { return kodeResep; }
    public String getDaftarObat() { return String.join(", ", daftarObat); }
    public void tambahObat(String namaObat) {
        if (namaObat == null || namaObat.isBlank()) throw new IllegalArgumentException("Nama obat wajib diisi.");
        daftarObat.add(namaObat.trim());
    }
}
