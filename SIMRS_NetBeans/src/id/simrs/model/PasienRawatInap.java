package id.simrs.model;
import id.simrs.exception.KuotaKamarPenuhException;
public class PasienRawatInap extends Pasien {
    private String nomorKamar;
    private int lamaInapHari;
    public PasienRawatInap(String noRm, String nama, int umur, String telepon, String nomorKamar, int lamaInapHari)
            throws KuotaKamarPenuhException {
        super(noRm,nama,umur,telepon);
        if (nomorKamar == null || nomorKamar.isBlank()) throw new KuotaKamarPenuhException("Nomor kamar belum tersedia.");
        if (lamaInapHari < 1) throw new IllegalArgumentException("Lama inap minimal satu hari.");
        this.nomorKamar = nomorKamar; this.lamaInapHari = lamaInapHari;
    }
    public String getNomorKamar() { return nomorKamar; }
    public int getLamaInapHari() { return lamaInapHari; }
    @Override public String jenisLayanan() { return "RAWAT_INAP"; }
}
