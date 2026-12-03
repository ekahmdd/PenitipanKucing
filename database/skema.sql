-- Skema database PenitipanKucing (PostgreSQL 16+).
-- Jalankan di database "penitipan_kucing" (pgAdmin: klik kanan database -> Query Tool -> tempel -> F5).
-- Aman dijalankan ulang: memakai IF NOT EXISTS, tidak menghapus data yang sudah ada.

-- ============ Akun admin ============
-- salt dan hash disimpan sebagai teks Base64 (hash SHA-256 + salt acak); password tidak disimpan apa adanya.
CREATE TABLE IF NOT EXISTS akun (
    id_akun  BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    username TEXT NOT NULL,
    salt     TEXT NOT NULL,
    hash     TEXT NOT NULL,
    nama     TEXT NOT NULL,
    email    TEXT NOT NULL,
    telepon  TEXT NOT NULL
);
CREATE UNIQUE INDEX IF NOT EXISTS ux_akun_username ON akun (lower(username));
CREATE UNIQUE INDEX IF NOT EXISTS ux_akun_email    ON akun (lower(email));

-- ============ Kucing ============
-- "urutan" menjaga urutan data seperti urutan di linked list saat dimuat ke memori.
CREATE TABLE IF NOT EXISTS kucing (
    urutan          BIGINT GENERATED ALWAYS AS IDENTITY,
    id_kucing       TEXT PRIMARY KEY,
    nama            TEXT NOT NULL,
    jenis_kelamin   TEXT NOT NULL CHECK (jenis_kelamin IN ('Jantan', 'Betina')),
    ras             TEXT NOT NULL,
    umur            INTEGER NOT NULL CHECK (umur >= 0),
    warna           TEXT NOT NULL,
    nama_pemilik    TEXT NOT NULL,
    telepon_pemilik TEXT NOT NULL
);
CREATE UNIQUE INDEX IF NOT EXISTS ux_kucing_id ON kucing (lower(id_kucing));

-- ============ Penitipan ============
-- Menghapus kucing ikut menghapus riwayat penitipannya (sama seperti perilaku aplikasi).
CREATE TABLE IF NOT EXISTS penitipan (
    urutan          BIGINT GENERATED ALWAYS AS IDENTITY,
    id_penitipan    TEXT PRIMARY KEY,
    id_kucing       TEXT NOT NULL REFERENCES kucing (id_kucing) ON UPDATE CASCADE ON DELETE CASCADE,
    tanggal_masuk   DATE NOT NULL,
    tanggal_keluar  DATE NOT NULL,
    jenis_perawatan TEXT NOT NULL,
    catatan         TEXT NOT NULL DEFAULT '',
    status          TEXT NOT NULL CHECK (status IN ('Sedang Dititipkan', 'Selesai')),
    CONSTRAINT ck_penitipan_tanggal CHECK (tanggal_keluar >= tanggal_masuk)
);
CREATE UNIQUE INDEX IF NOT EXISTS ux_penitipan_id ON penitipan (lower(id_penitipan));
-- Satu kucing hanya boleh punya satu penitipan aktif (dijaga juga oleh database).
CREATE UNIQUE INDEX IF NOT EXISTS ux_satu_aktif_per_kucing ON penitipan (id_kucing) WHERE status = 'Sedang Dititipkan';
CREATE INDEX IF NOT EXISTS ix_penitipan_kucing ON penitipan (id_kucing);

-- ============ Pemeriksaan (opsional) ============
-- SELECT table_name FROM information_schema.tables WHERE table_schema = 'public' ORDER BY table_name;

-- ============ Mengulang dari awal (HATI-HATI: menghapus semua data) ============
-- DROP TABLE IF EXISTS penitipan, kucing, akun;
