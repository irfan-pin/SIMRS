package id.simrs.strategy;
import id.simrs.exception.StatusMedisTidakValidException;
public class PembayaranAsuransi implements StrategiPembayaran {
    private final String nomorPolis;
    public PembayaranAsuransi(String nomorPolis) {
        if (nomorPolis == null || nomorPolis.isBlank()) throw new IllegalArgumentException("Nomor polis wajib diisi.");
        this.nomorPolis = nomorPolis;
    }
    public String getNomorPolis() { return nomorPolis; }
    @Override public double prosesPembayaran(double total) throws StatusMedisTidakValidException {
        if (total <= 0) throw new StatusMedisTidakValidException("Total tagihan harus lebih dari nol.");
        return total; // jumlah yang dibayar
    }
    @Override public String namaMetode() { return "ASURANSI"; }
}
