package id.simrs.model;
public class PasienRawatJalan extends Pasien {
    private String poliTujuan;
    public PasienRawatJalan(String noRm, String nama, int umur, String telepon, String poliTujuan) {
        super(noRm,nama,umur,telepon);
        if (poliTujuan == null || poliTujuan.isBlank()) throw new IllegalArgumentException("Poli tujuan wajib diisi.");
        this.poliTujuan = poliTujuan;
    }
    public String getPoliTujuan() { return poliTujuan; }
    @Override public String jenisLayanan() { return "RAWAT_JALAN"; }
}
