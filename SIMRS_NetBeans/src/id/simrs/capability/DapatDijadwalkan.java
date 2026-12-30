package id.simrs.capability;
import java.time.LocalDateTime;
public interface DapatDijadwalkan {
    void aturJadwal(LocalDateTime mulai, LocalDateTime selesai);
    void batalkanJadwal();
}
