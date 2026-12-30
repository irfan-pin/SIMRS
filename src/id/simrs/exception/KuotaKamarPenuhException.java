package id.simrs.exception;
/** Dilempar ketika kamar rawat inap tidak memiliki kapasitas tersedia. */
public class KuotaKamarPenuhException extends Exception {
    public KuotaKamarPenuhException(String message) { super(message); }
}
