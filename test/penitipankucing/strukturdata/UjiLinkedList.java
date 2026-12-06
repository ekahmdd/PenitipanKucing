package penitipankucing.strukturdata;

import java.time.LocalDate;
import java.util.Arrays;
import penitipankucing.model.*;

public class UjiLinkedList {
    private static void cek(boolean benar) {
        if (!benar) throw new AssertionError("Rantai linked list tidak sesuai");
    }

    private static Kucing kucing(String id) {
        return new Kucing(id, "Milo", Kucing.JANTAN, "Persia", 2, "Putih", new Pemilik("Budi", "081234567890"));
    }

    private static Penitipan penitipan(String id) {
        return new Penitipan(id, "K001", LocalDate.of(2026, 12, 6), LocalDate.of(2026, 12, 7),
                "Grooming", "", Penitipan.STATUS_SELESAI);
    }

    public static void main(String[] args) {
        ujiKucing();
        ujiPenitipan();
        System.out.println("LULUS: kedua linked list, cari ID, hapus awal/tengah/akhir, isi ulang, dan array salinan.");
    }

    private static void ujiKucing() {
        KucingLinkedList daftar = new KucingLinkedList();
        Kucing a = kucing("K001"), b = kucing("K002"), c = kucing("K003"), d = kucing("K004");
        cek(daftar.getJumlah() == 0 && daftar.toArray().length == 0 && !daftar.hapus(a));
        daftar.tambah(a); daftar.tambah(b); daftar.tambah(c); daftar.tambah(d);
        cek(Arrays.equals(daftar.toArray(), new Kucing[]{a,b,c,d}));
        cek(daftar.cariById(" k002 ") == b && daftar.cariById(null) == null && daftar.cariById("hilang") == null);
        cek(daftar.hapus(b) && daftar.hapus(a) && daftar.hapus(d));
        cek(daftar.getJumlah() == 1 && daftar.toArray()[0] == c);
        daftar.tambah(a);
        cek(Arrays.equals(daftar.toArray(), new Kucing[]{c,a}));
        cek(daftar.hapus(c) && daftar.hapus(a) && daftar.getJumlah() == 0);
        daftar.tambah(d);
        Kucing[] salinan = daftar.toArray(); salinan[0] = a;
        cek(daftar.toArray()[0] == d && daftar.getJumlah() == 1);
        try { daftar.tambah(null); throw new AssertionError("Null diterima"); }
        catch (IllegalArgumentException expected) { }
    }

    private static void ujiPenitipan() {
        PenitipanLinkedList daftar = new PenitipanLinkedList();
        Penitipan a = penitipan("P001"), b = penitipan("P002"), c = penitipan("P003"), d = penitipan("P004");
        cek(daftar.getJumlah() == 0 && daftar.toArray().length == 0 && !daftar.hapus(a));
        daftar.tambah(a); daftar.tambah(b); daftar.tambah(c); daftar.tambah(d);
        cek(Arrays.equals(daftar.toArray(), new Penitipan[]{a,b,c,d}));
        cek(daftar.cariById(" p002 ") == b && daftar.cariById(null) == null && daftar.cariById("hilang") == null);
        cek(daftar.hapus(b) && daftar.hapus(a) && daftar.hapus(d));
        cek(daftar.getJumlah() == 1 && daftar.toArray()[0] == c);
        daftar.tambah(a);
        cek(Arrays.equals(daftar.toArray(), new Penitipan[]{c,a}));
        cek(daftar.hapus(c) && daftar.hapus(a) && daftar.getJumlah() == 0);
        daftar.tambah(d);
        Penitipan[] salinan = daftar.toArray(); salinan[0] = a;
        cek(daftar.toArray()[0] == d && daftar.getJumlah() == 1);
        try { daftar.tambah(null); throw new AssertionError("Null diterima"); }
        catch (IllegalArgumentException expected) { }
    }
}
