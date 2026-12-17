package datastructures;

import model.Gorev;

public class GorevLinkedList {
    private static class Node {
        Gorev veri;
        Node onceki;
        Node sonraki;

        Node(Gorev veri) {
            this.veri = veri;
        }
    }

    private Node head; // Baş
    private Node tail; // En son oluyor.
    private int boyut = 0;

    // Sona O(1) ekleme
    public void ekle(Gorev gorev) {
        Node yeni = new Node(gorev);
        if (head == null) {
            head = tail = yeni;
        } else { // A, B (tail)  C (yeni)
            tail.sonraki = yeni; // A <-> B -> C
            yeni.onceki = tail; // İkili bağlı liste bu. // A <-> B <-> C
            tail = yeni; // C (tail)
        }
        boyut++;
    }

    // Görev numarasına göre silme ve silinen görevi döndürme
    public Gorev sil(int gorevNo) {
        Node gecici = head; // geçici bir işaretçi listeyi dolaşsın istiyoruz.
        while (gecici != null) { // A <-> B <-> C // B'yi sildiğimizi varsayalım.
            if (gecici.veri.getGorevNo() == gorevNo) {
                if (gecici.onceki != null) {
                    gecici.onceki.sonraki = gecici.sonraki;
                } else {
                    head = gecici.sonraki;
                }

                if (gecici.sonraki != null) {
                    gecici.sonraki.onceki = gecici.onceki; // gecici.sonraki.onceki yapmamızın sebebi örneğin A <-> B <-> C için A'nın "sağa" bakan okunu nitelemek. Okun yönünü değiştireceğiz çünkü.
                } else {
                    tail = gecici.onceki;
                }

                boyut--;
                return gecici.veri;
            }
            gecici = gecici.sonraki;
        }
        return null;
    }

    public Gorev ara(int gorevNo) {
        Node gecici = head;
        while (gecici != null) {
            if (gecici.veri.getGorevNo() == gorevNo) {
                return gecici.veri;
            }
            gecici = gecici.sonraki;
        }
        return null;
    }
    // Önce sayan sonra da oluşturduğu dizinin içini dolduran arama yapısı.
    public Gorev[] ara(String gorevAdi) {
        int eslesenSayisi = 0;
        String aranan = gorevAdi.toLowerCase();
        Node gecici = head;
        while (gecici != null) {
            if (gecici.veri.getGorevAdi().toLowerCase().contains(aranan)) {
                eslesenSayisi++;
            }
            gecici = gecici.sonraki;
        }

        Gorev[] sonuclar = new Gorev[eslesenSayisi]; // eslesenSayisi kadar yer ayırtıp dizi oluştururuz.
        int indeks = 0;
        gecici = head; // Aynı işaretçiyi kullanıyoruz.
        while (gecici != null) {
            if (gecici.veri.getGorevAdi().toLowerCase().contains(aranan)) {
                sonuclar[indeks++] = gecici.veri;
            }
            gecici = gecici.sonraki;
        }
        return sonuclar;
    }

    public Gorev[] tumGorevler() {
        Gorev[] dizi = new Gorev[boyut];
        int indeks = 0;
        Node gecici = head;
        while (gecici != null) {
            dizi[indeks++] = gecici.veri; // indeks++ önce indeksi kullanır sonra 1 artırır. i++'yı düşün.
            gecici = gecici.sonraki;
        }
        return dizi;
    }

    public int getBoyut() {
        return boyut;
    }
}