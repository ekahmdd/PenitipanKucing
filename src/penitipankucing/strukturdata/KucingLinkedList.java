package penitipankucing.strukturdata;

import penitipankucing.model.Kucing;

// Linked list khusus Kucing; setiap node menyimpan data dan next.
public class KucingLinkedList {
    private static class NodeKucing {
        private final Kucing data;
        private NodeKucing next;

        NodeKucing(Kucing data) {
            this.data = data;
        }
    }

    private NodeKucing head;
    private NodeKucing tail;
    private int jumlah;

    public void tambah(Kucing data) {
        if (data == null) {
            throw new IllegalArgumentException("Data tidak boleh kosong.");
        }
        NodeKucing baru = new NodeKucing(data);
        if (head == null) {
            head = baru;
        } else {
            tail.next = baru;
        }
        tail = baru;
        jumlah++;
    }

    public Kucing cariById(String id) {
        if (id == null) {
            return null;
        }
        NodeKucing bantu = head;
        while (bantu != null) {
            if (bantu.data.getIdKucing().equalsIgnoreCase(id.trim())) {
                return bantu.data;
            }
            bantu = bantu.next;
        }
        return null;
    }

    // Hapus objek yang dipilih, lalu sambungkan kembali rantai node.
    public boolean hapus(Kucing data) {
        NodeKucing sebelum = null;
        NodeKucing bantu = head;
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
    public Kucing[] toArray() {
        Kucing[] hasil = new Kucing[jumlah];
        NodeKucing bantu = head;
        int i = 0;
        while (bantu != null) {
            hasil[i] = bantu.data;
            i++;
            bantu = bantu.next;
        }
        return hasil;
    }
}
