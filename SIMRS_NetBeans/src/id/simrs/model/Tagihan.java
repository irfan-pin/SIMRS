package id.simrs.model;
import id.simrs.strategy.StrategiPembayaran;
import id.simrs.exception.StatusMedisTidakValidException;
public class Tagihan {
    private final String nomorTagihan;
    private final Pasien pasien;
    private double total;
    private boolean lunas;
    private StrategiPembayaran strategi;
    public Tagihan(String nomor, Pasien pasien, double total, StrategiPembayaran strategi) {
        if (nomor == null || nomor.isBlank() || pasien == null || total <= 0 || strategi == null)
            throw new IllegalArgumentException("Data tagihan tidak valid.");
        this.nomorTagihan=nomor; this.pasien=pasien; this.total=total; this.strategi=strategi; this.lunas=false;
    }
    public String getNomorTagihan() { return nomorTagihan; }
    public Pasien getPasien() { return pasien; }
    public String getMetode() { return strategi.namaMetode(); }
    @Override public String toString() { return nomorTagihan + " - " + pasien.getNama(); }
    public double getTotal() { return total; }
    public boolean isLunas() { return lunas; }
    public void setStrategi(StrategiPembayaran strategi) {
        if (strategi == null) throw new IllegalArgumentException("Strategi pembayaran wajib diisi.");
        this.strategi=strategi;
    }
    public void bayar() throws StatusMedisTidakValidException {
        if (lunas) throw new StatusMedisTidakValidException("Tagihan sudah lunas.");
        strategi.prosesPembayaran(total);
        lunas = true;
    }
}
