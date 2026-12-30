package id.simrs.strategy;
import id.simrs.exception.StatusMedisTidakValidException;
public interface StrategiPembayaran {
    double prosesPembayaran(double total) throws StatusMedisTidakValidException;
    String namaMetode();
}
