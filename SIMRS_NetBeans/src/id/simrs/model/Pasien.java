package id.simrs.model;
/** Data dasar pasien. Data sensitif tidak diekspos seluruhnya melalui getter. */
public abstract class Pasien {
    private final String nomorRekamMedis;
    private String nama;
    private int umur;
    private String nomorTelepon;
    public Pasien(String nomorRekamMedis, String nama, int umur, String nomorTelepon) {
        if (nomorRekamMedis == null || nomorRekamMedis.isBlank() || nama == null || nama.isBlank() || umur < 0)
            throw new IllegalArgumentException("Data pasien tidak valid.");
        this.nomorRekamMedis = nomorRekamMedis; this.nama = nama; this.umur = umur; this.nomorTelepon = nomorTelepon;
    }
    public String getNomorRekamMedis() { return nomorRekamMedis; }
    public String getNama() { return nama; }
    public int getUmur() { return umur; }
    public abstract String jenisLayanan();
    @Override public String toString() { return nomorRekamMedis + " - " + nama; }
}
