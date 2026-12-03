package penitipankucing.strukturdata;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

// Menguji perubahan rantai node, terutama head/tail setelah penghapusan.
public class UjiLinkedList {
    private static void cek(boolean kondisi) {
        if (!kondisi) throw new AssertionError("Rantai linked list tidak sesuai");
    }

    private static void isi(LinkedListManual<String> daftar, String... harapan) {
        cek(daftar.size() == harapan.length);
        cek(Arrays.equals(daftar.toArray(String[]::new), harapan));
        int i = 0;
        for (String nilai : daftar) cek(java.util.Objects.equals(nilai, harapan[i++]));
        cek(i == harapan.length);
    }

    public static void main(String[] args) {
        LinkedListManual<String> daftar = new LinkedListManual<>();
        isi(daftar);
        cek(!daftar.remove("hilang"));
        daftar.add("A"); daftar.add("B"); daftar.add("C"); daftar.add("D");
        isi(daftar, "A", "B", "C", "D");
        cek(daftar.remove("B")); // Node tengah.
        isi(daftar, "A", "C", "D");
        cek(daftar.remove("A")); // Head.
        isi(daftar, "C", "D");
        cek(daftar.remove("D")); // Tail.
        daftar.add("E");
        isi(daftar, "C", "E");
        cek(daftar.get(1).equals("E"));
        cek(daftar.remove("C"));
        cek(daftar.remove("E")); // Satu node terakhir: head dan tail harus kosong.
        isi(daftar);
        daftar.add("F");
        isi(daftar, "F");
        String[] array = daftar.toArray(String[]::new);
        array[0] = "diubah";
        isi(daftar, "F");
        Iterator<String> iterator = daftar.iterator();
        cek(iterator.next().equals("F") && !iterator.hasNext());
        try { iterator.next(); throw new AssertionError("Iterator melewati akhir"); }
        catch (NoSuchElementException expected) { }
        try { iterator.remove(); throw new AssertionError("Iterator bisa mengubah list"); }
        catch (UnsupportedOperationException expected) { }
        for (int indeks : new int[]{-1, 1}) {
            try { daftar.get(indeks); throw new AssertionError("Indeks tidak valid diterima"); }
            catch (IndexOutOfBoundsException expected) { }
        }
        daftar.add(null);
        cek(daftar.remove(null));
        isi(daftar, "F");
        System.out.println("LULUS: linked list kosong, tambah, hapus head/tengah/tail, isi ulang, array, indeks, dan iterator.");
    }
}
