package penitipankucing.strukturdata;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.IntFunction;

// Singly linked list buatan sendiri. T adalah tipe data, misalnya Kucing atau Penitipan.
public class LinkedListManual<T> implements Iterable<T> {
    // Setiap node menyimpan satu data dan alamat node berikutnya.
    private static class Node<T> {
        private final T data;
        private Node<T> next;

        Node(T data) { this.data = data; }
    }

    private Node<T> head;
    private Node<T> tail;
    private int jumlah;

    // Tail memungkinkan penambahan di akhir tanpa menelusuri seluruh list.
    public void add(T data) {
        Node<T> baru = new Node<>(data);
        if (head == null) head = baru;
        else tail.next = baru;
        tail = baru;
        jumlah++;
    }

    // Sambungkan node sebelumnya ke penerus target; perbarui head/tail jika diperlukan.
    public boolean remove(T data) {
        Node<T> sebelum = null;
        Node<T> bantu = head;
        while (bantu != null) {
            if (Objects.equals(bantu.data, data)) {
                if (sebelum == null) head = bantu.next;
                else sebelum.next = bantu.next;
                if (bantu == tail) tail = sebelum;
                jumlah--;
                return true;
            }
            sebelum = bantu;
            bantu = bantu.next;
        }
        return false;
    }

    public int size() { return jumlah; }

    // Akses indeks harus berjalan dari head karena node tidak disimpan dalam array.
    public T get(int indeks) {
        if (indeks < 0 || indeks >= jumlah) throw new IndexOutOfBoundsException(indeks);
        Node<T> bantu = head;
        for (int i = 0; i < indeks; i++) bantu = bantu.next;
        return bantu.data;
    }

    // Array hanya untuk keluaran ke tampilan; data utama tetap tersimpan sebagai node.
    public T[] toArray(IntFunction<T[]> pembuatArray) {
        T[] hasil = pembuatArray.apply(jumlah);
        int i = 0;
        for (T data : this) hasil[i++] = data;
        return hasil;
    }

    // Iterator memungkinkan for-each menelusuri next tanpa membuka akses node ke luar.
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Node<T> bantu = head;

            public boolean hasNext() { return bantu != null; }

            public T next() {
                if (!hasNext()) throw new NoSuchElementException();
                T data = bantu.data;
                bantu = bantu.next;
                return data;
            }
        };
    }
}
