package id.simrs.model;
/** Identitas umum pengguna sistem rumah sakit. */
public abstract class Pengguna {
    private final String idPengguna;
    private String nama;
    private String nomorTelepon;
    public Pengguna(String idPengguna, String nama, String nomorTelepon) {
        if (idPengguna == null || idPengguna.isBlank() || nama == null || nama.isBlank())
            throw new IllegalArgumentException("ID dan nama wajib diisi.");
        this.idPengguna = idPengguna; this.nama = nama; this.nomorTelepon = nomorTelepon;
    }
    public String getIdPengguna() { return idPengguna; }
    public String getNama() { return nama; }
    public void setNama(String nama) {
        if (nama == null || nama.isBlank()) throw new IllegalArgumentException("Nama tidak boleh kosong.");
        this.nama = nama;
    }
    public abstract String getPeran();
    @Override public String toString() { return idPengguna + " - " + nama; }
}
