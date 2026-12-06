package penitipankucing.strukturdata;

import penitipankucing.model.Penitipan;

// Linked list khusus Penitipan; setiap node menyimpan data dan next.
public class PenitipanLinkedList {
    private static class NodePenitipan {
        private final Penitipan data;
        private NodePenitipan next;

        NodePenitipan(Penitipan data) {
            this.data = data;
        }
    }

    private NodePenitipan head;
    private NodePenitipan tail;
    private int jumlah;

    public void tambah(Penitipan data) {
        if (data == null) {
            throw new IllegalArgumentException("Data tidak boleh kosong.");
        }
        NodePenitipan baru = new NodePenitipan(data);
        if (head == null) {
            head = baru;
        } else {
            tail.next = baru;
        }
        tail = baru;
        jumlah++;
    }

    public Penitipan cariById(String id) {
        if (id == null) {
            return null;
        }
        NodePenitipan bantu = head;
        while (bantu != null) {
            if (bantu.data.getIdPenitipan().equalsIgnoreCase(id.trim())) {
                return bantu.data;
            }
            bantu = bantu.next;
        }
        return null;
    }

    // Hapus objek yang dipilih, lalu sambungkan kembali rantai node.
    public boolean hapus(Penitipan data) {
        NodePenitipan sebelum = null;
        NodePenitipan bantu = head;
        while (bantu != null) {
            if (bantu.data == data) {
                if (sebelum == null) {
                    head = bantu.next;
                } else {
                    sebelum.next = bantu.next;
                }
                if (bantu == tail) {
                    tail = sebelum;
                }
                jumlah--;
                return true;
            }
            sebelum = bantu;
            bantu = bantu.next;
        }
        return false;
    }

    public int getJumlah() {
        return jumlah;
    }

    // Salin referensi data ke array untuk dibaca tampilan/pengelola.
    public Penitipan[] toArray() {
        Penitipan[] hasil = new Penitipan[jumlah];
        NodePenitipan bantu = head;
        int i = 0;
        while (bantu != null) {
            hasil[i] = bantu.data;
            i++;
            bantu = bantu.next;
        }
        return hasil;
    }
}
