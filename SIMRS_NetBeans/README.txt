PROJECT SIMRS - JAVA SWING
==========================

Cara membuka di Apache NetBeans:
1. Ekstrak file ZIP.
2. Buka NetBeans.
3. Pilih File > Open Project.
4. Pilih folder SIMRS_NetBeans hasil ekstrak.
5. Jika NetBeans tidak mengenali project otomatis, buat Java Application baru bernama SIMRS_NetBeans,
   lalu salin folder src dari ZIP ke dalam project tersebut.
6. Pastikan Main Class adalah id.simrs.Main.
7. Klik Run Project (F6).

Struktur:
src/id/simrs/Main.java                  = titik awal aplikasi
src/id/simrs/gui/DashboardGUI.java      = tampilan GUI Swing
src/id/simrs/model/                     = class data SIMRS
src/id/simrs/controller/                = pengelola data
src/id/simrs/strategy/                  = metode pembayaran
src/id/simrs/observer/                  = notifikasi
src/id/simrs/capability/                = interface jadwal
src/id/simrs/exception/                 = custom exception

Catatan:
- Aplikasi menggunakan Java Swing dan ArrayList (penyimpanan sementara).
- Data akan hilang ketika aplikasi ditutup.
- Ini adalah aplikasi demonstrasi akademik, bukan sistem untuk mengelola data pasien sungguhan.
- Modul rekam medis, resep, janji temu, dan pembayaran mengikuti rancangan pada PDF UAS.
- Urutan demo: daftar pasien, tambah dokter, janji temu, rekam medis, status, tagihan.
- Butuh JDK 17 atau lebih baru.
