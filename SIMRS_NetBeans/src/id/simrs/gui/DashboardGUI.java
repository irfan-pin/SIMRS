package id.simrs.gui;

import id.simrs.controller.ManajemenRumahSakit;
import id.simrs.model.*;
import id.simrs.strategy.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.*;
import java.time.format.DateTimeFormatter;

public class DashboardGUI extends JFrame {
    private static final DateTimeFormatter F = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private final ManajemenRumahSakit sistem = new ManajemenRumahSakit("SIMRS - Rumah Sakit");
    private final DefaultTableModel pasienT = model("No. RM | Nama | Layanan | Status");
    private final DefaultTableModel petugasT = model("ID", "Nama", "Peran", "Spesialisasi / Unit", "Jam Kerja");
    private final DefaultTableModel janjiT = model("Kode", "Pasien", "Dokter", "Waktu", "Status");
    private final DefaultTableModel rekamT = model("Kode", "Pasien", "Diagnosis", "Resep", "Tanggal");
    private final DefaultTableModel tagihanT = model("Nomor", "Pasien", "Total", "Metode", "Status");
    // Satu komponen Swing hanya bisa berada di satu panel, jadi tiap tab punya combo sendiri.
    private final JComboBox<Pasien> pasienJanji = new JComboBox<>(), pasienRekam = new JComboBox<>(),
            pasienStatus = new JComboBox<>(), pasienTagihan = new JComboBox<>();
    private final JComboBox<Dokter> dokterJanji = new JComboBox<>(), dokterRekam = new JComboBox<>();
    private final JComboBox<Tagihan> pilihTagihan = new JComboBox<>();
    private final JLabel ringkas = new JLabel();

    public DashboardGUI() {
        super("SIMRS - Sistem Informasi Manajemen Rumah Sakit");
        setSize(1050, 680);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        sistem.tambahPengamat((rm, status) -> info("Notifikasi: pasien " + rm + " sekarang " + status));
        JTabbedPane tabs = new JTabbedPane();
        ringkas.setFont(new Font("Arial", Font.BOLD, 20));
        ringkas.setHorizontalAlignment(SwingConstants.CENTER);
        tabs.addTab("Dashboard", ringkas);
        tabs.addTab("Pendaftaran Pasien", pendaftaran());
        tabs.addTab("Dokter & Perawat", petugas());
        tabs.addTab("Janji Temu", janji());
        tabs.addTab("Rekam Medis & Resep", rekam());
        tabs.addTab("Status Perawatan", status());
        tabs.addTab("Tagihan & Pembayaran", tagihan());
        add(tabs);
        segarkan();
    }

    private JPanel pendaftaran() {
        JTextField nama = f(), umur = f(), telp = f(), poli = f(), kamar = f(), lama = f();
        JComboBox<String> jenis = new JComboBox<>(new String[]{"Rawat Jalan", "Rawat Inap"});
        return tab(pasienT, form("Nama Pasien", nama, "Umur", umur, "No. Telepon", telp, "Jenis Layanan", jenis,
                "Poli Tujuan (rawat jalan)", poli, "Nomor Kamar (rawat inap)", kamar, "Lama Inap (hari)", lama),
            tombol("Daftarkan Pasien", () -> {
                String rm = sistem.kodeBaru("RM");
                int u = Integer.parseInt(umur.getText().trim());
                Pasien p = jenis.getSelectedIndex() == 0
                        ? new PasienRawatJalan(rm, nama.getText(), u, telp.getText(), poli.getText())
                        : new PasienRawatInap(rm, nama.getText(), u, telp.getText(), kamar.getText(),
                                Integer.parseInt(lama.getText().trim()));
                sistem.daftarkanPasien(p);
                for (JTextField x : new JTextField[]{nama, umur, telp, poli, kamar, lama}) x.setText("");
                info("Pasien terdaftar dengan nomor " + rm);
            }));
    }

    private JPanel petugas() {
        JTextField id = f(), nama = f(), detail = f(), mulai = f(), selesai = f();
        mulai.setText("08:00");
        selesai.setText("16:00");
        JComboBox<String> peran = new JComboBox<>(new String[]{"Dokter", "Perawat"});
        return tab(petugasT, form("ID", id, "Nama", nama, "Jenis Petugas", peran, "Spesialisasi / Unit Kerja", detail,
                "Jam Mulai (HH:mm)", mulai, "Jam Selesai (HH:mm)", selesai),
            tombol("Tambah Petugas", () -> {
                LocalDateTime a = LocalDate.now().atTime(LocalTime.parse(mulai.getText().trim()));
                LocalDateTime b = LocalDate.now().atTime(LocalTime.parse(selesai.getText().trim()));
                Pengguna p;
                if (peran.getSelectedIndex() == 0) {
                    Dokter d = new Dokter(id.getText(), nama.getText(), "", detail.getText());
                    d.aturJadwal(a, b);
                    p = d;
                } else {
                    Perawat n = new Perawat(id.getText(), nama.getText(), "", detail.getText());
                    n.aturJadwal(a, b);
                    p = n;
                }
                sistem.tambahPetugas(p);
                info(p.getPeran() + " berhasil ditambahkan.");
            }));
    }

    private JPanel janji() {
        JTextField waktu = f();
        waktu.setText(LocalDate.now().plusDays(1).atTime(9, 0).format(F));
        return tab(janjiT, form("Pasien", pasienJanji, "Dokter", dokterJanji, "Waktu (yyyy-MM-dd HH:mm)", waktu),
            tombol("Buat Janji Temu", () -> {
                sistem.buatJanji((Pasien) pasienJanji.getSelectedItem(), (Dokter) dokterJanji.getSelectedItem(),
                        LocalDateTime.parse(waktu.getText().trim(), F));
                info("Janji temu berhasil dibuat.");
            }));
    }

    private JPanel rekam() {
        JTextField diagnosis = f(), obat = f();
        return tab(rekamT, form("Pasien", pasienRekam, "Dokter Pemeriksa", dokterRekam, "Diagnosis", diagnosis,
                "Obat (opsional, pisahkan koma)", obat),
            tombol("Simpan Rekam Medis", () -> {
                Pasien p = (Pasien) pasienRekam.getSelectedItem();
                Dokter d = (Dokter) dokterRekam.getSelectedItem();
                if (p == null || d == null) throw new IllegalStateException("Tambahkan pasien dan dokter dahulu.");
                RekamMedis r = new RekamMedis(sistem.kodeBaru("REK"), p, null, LocalDate.now());
                r.setDiagnosis(diagnosis.getText());
                Resep resep = null;
                if (!obat.getText().isBlank()) {
                    resep = new Resep(sistem.kodeBaru("RSP"), p, d);
                    for (String o : obat.getText().split(",")) resep.tambahObat(o);
                }
                sistem.simpanRekamMedis(r, resep);
                diagnosis.setText("");
                obat.setText("");
                info("Rekam medis berhasil disimpan.");
            }));
    }

    private JPanel status() {
        JComboBox<StatusPerawatan> baru = new JComboBox<>(StatusPerawatan.values());
        DefaultTableModel kosong = model("Keterangan");
        kosong.addRow(new Object[]{"Alur: TERDAFTAR > DIPERIKSA > DIRAWAT (khusus rawat inap) > SELESAI"});
        return tab(kosong, form("Pasien", pasienStatus, "Status Baru", baru),
            tombol("Ubah Status", () -> {
                Pasien p = (Pasien) pasienStatus.getSelectedItem();
                if (p == null) throw new IllegalStateException("Daftarkan pasien dahulu.");
                sistem.ubahStatusPerawatan(p.getNomorRekamMedis(), (StatusPerawatan) baru.getSelectedItem());
            }));
    }

    private JPanel tagihan() {
        JTextField total = f(), polis = f();
        JComboBox<String> metode = new JComboBox<>(new String[]{"Tunai", "Asuransi"});
        Buat strategi = () -> metode.getSelectedIndex() == 0 ? new PembayaranTunai() : new PembayaranAsuransi(polis.getText());
        return tab(tagihanT, form("Pasien", pasienTagihan, "Total Tagihan (angka)", total, "Metode", metode,
                "Nomor Polis (jika asuransi)", polis, "Tagihan yang dibayar", pilihTagihan),
            tombol("Buat Tagihan", () -> {
                Tagihan t = new Tagihan(sistem.kodeBaru("INV"), (Pasien) pasienTagihan.getSelectedItem(),
                        Double.parseDouble(total.getText().trim()), strategi.buat());
                sistem.tambahTagihan(t);
                info("Tagihan berhasil dibuat.");
            }),
            tombol("Proses Pembayaran", () -> {
                Tagihan t = (Tagihan) pilihTagihan.getSelectedItem();
                if (t == null) throw new IllegalStateException("Belum ada tagihan.");
                t.setStrategi(strategi.buat()); // Strategy Pattern
                t.bayar();
                info("Pembayaran " + t.getNomorTagihan() + " berhasil melalui " + t.getMetode());
            }));
    }

    /** Memuat ulang semua tabel, pilihan, dan ringkasan setelah ada perubahan data. */
    private void segarkan() {
        for (DefaultTableModel m : new DefaultTableModel[]{pasienT, petugasT, janjiT, rekamT, tagihanT}) m.setRowCount(0);
        for (String s : sistem.ringkasanPasien()) {
            String[] k = s.split(" \\| ");
            String[] id = k[0].split(" - ", 2);
            pasienT.addRow(new Object[]{id[0], id[1], k[1], k[2]});
        }
        for (Pengguna p : sistem.getDaftarPetugas()) { // polimorfisme: getPeran()
            boolean dokter = p instanceof Dokter;
            petugasT.addRow(new Object[]{p.getIdPengguna(), p.getNama(), p.getPeran(),
                    dokter ? ((Dokter) p).getSpesialisasi() : ((Perawat) p).getUnitKerja(),
                    dokter ? ((Dokter) p).getJamKerja() : ((Perawat) p).getJamKerja()});
        }
        for (JanjiTemu j : sistem.getDaftarJanji())
            janjiT.addRow(new Object[]{j.getKodeJanji(), j.getPasien().getNama(), j.getDokter().getNama(),
                    j.getWaktu().format(F), j.getStatus()});
        for (RekamMedis r : sistem.getDaftarRekamMedis()) {
            Resep x = sistem.getResep(r.getKodeRekamMedis());
            rekamT.addRow(new Object[]{r.getKodeRekamMedis(), r.getPasien().getNama(), r.getDiagnosis(),
                    x == null ? "-" : x.getDaftarObat(), r.getTanggalPemeriksaan()});
        }
        for (Tagihan t : sistem.getDaftarTagihan())
            tagihanT.addRow(new Object[]{t.getNomorTagihan(), t.getPasien().getNama(), String.format("Rp %.0f", t.getTotal()),
                    t.isLunas() ? t.getMetode() : "-", t.isLunas() ? "LUNAS" : "BELUM LUNAS"});
        for (JComboBox<Pasien> c : java.util.List.of(pasienJanji, pasienRekam, pasienStatus, pasienTagihan))
            isi(c, sistem.getDaftarPasien().stream().toList());
        java.util.List<Dokter> dokter = sistem.getDaftarPetugas().stream()
                .filter(p -> p instanceof Dokter).map(p -> (Dokter) p).toList();
        isi(dokterJanji, dokter);
        isi(dokterRekam, dokter);
        isi(pilihTagihan, sistem.getDaftarTagihan().stream().filter(t -> !t.isLunas()).toList());
        ringkas.setText("Total Pasien: " + sistem.getDaftarPasien().size() + "     Total Dokter: " + dokter.size()
                + "     Total Tagihan: " + sistem.getDaftarTagihan().size());
    }

    private <T> void isi(JComboBox<T> c, java.util.List<T> data) {
        Object pilihan = c.getSelectedItem();
        c.removeAllItems();
        data.forEach(c::addItem);
        if (pilihan != null && data.contains(pilihan)) c.setSelectedItem(pilihan);
    }
    private interface Aksi { void jalan() throws Exception; }
    private interface Buat { StrategiPembayaran buat(); }
    private JButton tombol(String teks, Aksi aksi) {
        JButton b = new JButton(teks);
        b.addActionListener(e -> {
            try { aksi.jalan(); }
            catch (NumberFormatException ex) { peringatan("Isian angka tidak valid."); }
            catch (java.time.format.DateTimeParseException ex) { peringatan("Format tanggal/jam salah."); }
            catch (Exception ex) { peringatan(ex.getMessage()); }
            segarkan();
        });
        return b;
    }
    private static DefaultTableModel model(String... kolom) {
        if (kolom.length == 1) kolom = kolom[0].split(" \\| ");
        return new DefaultTableModel(kolom, 0) { @Override public boolean isCellEditable(int r, int c) { return false; } };
    }
    private JPanel form(Object... isi) {
        JPanel p = new JPanel(new GridLayout(0, 2, 8, 8));
        for (int i = 0; i < isi.length; i += 2) { p.add(new JLabel((String) isi[i])); p.add((Component) isi[i + 1]); }
        return p;
    }
    private JPanel tab(DefaultTableModel m, JPanel form, JButton... tombol) {
        JPanel p = new JPanel(new BorderLayout(12, 12)), bawah = new JPanel();
        p.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        for (JButton b : tombol) bawah.add(b);
        p.add(form, BorderLayout.NORTH);
        p.add(new JScrollPane(new JTable(m)), BorderLayout.CENTER);
        p.add(bawah, BorderLayout.SOUTH);
        return p;
    }
    private JTextField f() { return new JTextField(18); }
    private void info(String s) { JOptionPane.showMessageDialog(this, s); }
    private void peringatan(String s) { JOptionPane.showMessageDialog(this, s, "Peringatan", JOptionPane.WARNING_MESSAGE); }
}
