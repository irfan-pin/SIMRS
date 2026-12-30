package id.simrs.controller;

import id.simrs.model.*;
import id.simrs.observer.PengamatPerawatan;
import id.simrs.exception.StatusMedisTidakValidException;
import java.time.LocalDateTime;
import java.util.*;

/** Pengendali proses pendaftaran, pemeriksaan, dan pembaruan status pasien. */
public class ManajemenRumahSakit {
    private final String namaRumahSakit;
    private final Map<String, Pasien> daftarPasien = new LinkedHashMap<>();
    private final Map<String, StatusPerawatan> statusPasien = new HashMap<>();
    private final List<PengamatPerawatan> pengamat = new ArrayList<>();
    private final List<Pengguna> daftarPetugas = new ArrayList<>();
    private final List<JanjiTemu> daftarJanji = new ArrayList<>();
    private final List<RekamMedis> daftarRekamMedis = new ArrayList<>();
    private final Map<String, Resep> daftarResep = new HashMap<>(); // kunci: kode rekam medis
    private final List<Tagihan> daftarTagihan = new ArrayList<>();
    private final Map<String, Integer> urut = new HashMap<>();

    public ManajemenRumahSakit(String nama) {
        if (nama == null || nama.isBlank()) throw new IllegalArgumentException("Nama rumah sakit wajib diisi.");
        this.namaRumahSakit = nama;
    }
    public String getNamaRumahSakit() { return namaRumahSakit; }
    public String kodeBaru(String awalan) { return String.format("%s-%03d", awalan, urut.merge(awalan, 1, Integer::sum)); }

    public void daftarkanPasien(Pasien pasien) {
        if (pasien == null) throw new IllegalArgumentException("Pasien tidak boleh null.");
        if (daftarPasien.putIfAbsent(pasien.getNomorRekamMedis(), pasien) != null)
            throw new IllegalArgumentException("Nomor rekam medis sudah terdaftar.");
        statusPasien.put(pasien.getNomorRekamMedis(), StatusPerawatan.TERDAFTAR);
    }
    public void tambahPengamat(PengamatPerawatan observer) {
        if (observer == null) throw new IllegalArgumentException("Pengamat tidak boleh null.");
        pengamat.add(observer);
    }
    public void ubahStatusPerawatan(String nomorRm, StatusPerawatan baru) throws StatusMedisTidakValidException {
        StatusPerawatan lama = statusPasien.get(nomorRm);
        if (lama == null) throw new StatusMedisTidakValidException("Pasien tidak ditemukan.");
        boolean sah = switch (lama) {
            case TERDAFTAR -> baru == StatusPerawatan.DIPERIKSA;
            case DIPERIKSA -> baru == StatusPerawatan.SELESAI
                    || (baru == StatusPerawatan.DIRAWAT && daftarPasien.get(nomorRm) instanceof PasienRawatInap);
            case DIRAWAT -> baru == StatusPerawatan.SELESAI;
            case SELESAI -> false;
        };
        if (!sah) throw new StatusMedisTidakValidException("Status tidak boleh berubah dari " + lama + " ke " + baru + ".");
        statusPasien.put(nomorRm, baru);
        for (PengamatPerawatan p : pengamat) p.terimaPembaruan(nomorRm, baru.name());
    }
    public List<String> ringkasanPasien() {
        List<String> hasil = new ArrayList<>();
        for (Pasien p : daftarPasien.values()) // polimorfisme: jenisLayanan()
            hasil.add(p + " | " + p.jenisLayanan() + " | " + statusPasien.get(p.getNomorRekamMedis()));
        return hasil;
    }
    public void tambahPetugas(Pengguna p) {
        for (Pengguna x : daftarPetugas)
            if (x.getIdPengguna().equalsIgnoreCase(p.getIdPengguna())) throw new IllegalArgumentException("ID petugas sudah dipakai.");
        daftarPetugas.add(p);
    }
    public void buatJanji(Pasien pasien, Dokter dokter, LocalDateTime waktu) {
        JanjiTemu j = new JanjiTemu("JT-000", pasien, dokter, waktu); // validasi kelengkapan
        if (waktu.isBefore(LocalDateTime.now())) throw new IllegalArgumentException("Waktu janji sudah lewat.");
        if (!dokter.tersediaPada(waktu)) throw new IllegalArgumentException("Di luar jam kerja dokter (" + dokter.getJamKerja() + ").");
        for (JanjiTemu x : daftarJanji)
            if (x.getDokter() == dokter && x.getWaktu().equals(waktu)) throw new IllegalArgumentException("Dokter sudah punya janji pada waktu itu.");
        daftarJanji.add(new JanjiTemu(kodeBaru("JT"), j.getPasien(), dokter, waktu));
    }
    public void simpanRekamMedis(RekamMedis r, Resep resep) throws StatusMedisTidakValidException {
        daftarRekamMedis.add(r);
        if (resep != null) daftarResep.put(r.getKodeRekamMedis(), resep);
        String rm = r.getPasien().getNomorRekamMedis();
        if (statusPasien.get(rm) == StatusPerawatan.TERDAFTAR) ubahStatusPerawatan(rm, StatusPerawatan.DIPERIKSA);
    }
    public void tambahTagihan(Tagihan t) { daftarTagihan.add(t); }

    public Collection<Pasien> getDaftarPasien() { return Collections.unmodifiableCollection(daftarPasien.values()); }
    public List<Pengguna> getDaftarPetugas() { return Collections.unmodifiableList(daftarPetugas); }
    public List<JanjiTemu> getDaftarJanji() { return Collections.unmodifiableList(daftarJanji); }
    public List<RekamMedis> getDaftarRekamMedis() { return Collections.unmodifiableList(daftarRekamMedis); }
    public Resep getResep(String kodeRekam) { return daftarResep.get(kodeRekam); }
    public List<Tagihan> getDaftarTagihan() { return Collections.unmodifiableList(daftarTagihan); }
}
