package id.simrs.strategy;
import id.simrs.exception.StatusMedisTidakValidException;
public class PembayaranTunai implements StrategiPembayaran {
    @Override public double prosesPembayaran(double total) throws StatusMedisTidakValidException {
        if (total <= 0) throw new StatusMedisTidakValidException("Total tagihan harus lebih dari nol.");
        return total; // jumlah yang dibayar
    }
    @Override public String namaMetode() { return "TUNAI"; }
}
