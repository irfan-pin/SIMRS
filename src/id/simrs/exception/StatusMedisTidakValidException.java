package id.simrs.exception;
/** Dilempar ketika tindakan medis atau perubahan status tidak sesuai aturan. */
public class StatusMedisTidakValidException extends Exception {
    public StatusMedisTidakValidException(String message) { super(message); }
}
