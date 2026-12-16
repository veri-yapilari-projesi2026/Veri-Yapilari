package datastructures;

import model.Gorev;
import java.time.LocalDate;

public class TaskPriorityQueue {
    private Gorev[] heap;
    private int boyut;
    private final boolean onceligeGore;

    public TaskPriorityQueue(int kapasite, boolean onceligeGore) {
        this.heap = new Gorev[Math.max(16, kapasite)];
        this.boyut = 0;
        this.onceligeGore = onceligeGore;
    }

    public void ekle(Gorev gorev) {
        if (gorev == null) {
            return;
        }
        if (boyut == heap.length) {
            Gorev[] yeni = new Gorev[heap.length * 2];
            System.arraycopy(heap, 0, yeni, 0, boyut);
            heap = yeni;
        }
        heap[boyut] = gorev;
        yukariTasi(boyut);
        boyut++;
    }

    public Gorev cikar() {
        if (boyut == 0) {
            return null;
        }
        Gorev kok = heap[0];
        boyut--;
        heap[0] = heap[boyut];
        heap[boyut] = null;
        if (boyut > 0) {
            asagiTasi(0);
        }
        return kok;
    }

    public boolean bosMu() {
        return boyut == 0;
    }

    public Gorev[] siraliCikar() {
        Gorev[] sonuc = new Gorev[boyut];
        int i = 0;
        while (!bosMu()) {
            sonuc[i++] = cikar();
        }
        return sonuc;
    }

    private void yukariTasi(int indeks) {
        while (indeks > 0) {
            int ebeveyn = (indeks - 1) / 2;
            if (karsilastir(heap[indeks], heap[ebeveyn]) < 0) {
                takas(indeks, ebeveyn);
                indeks = ebeveyn;
            } else {
                break;
            }
        }
    }

    private void asagiTasi(int indeks) {
        while (true) {
            int sol = 2 * indeks + 1;
            int sag = 2 * indeks + 2;
            int enKucuk = indeks;

            if (sol < boyut && karsilastir(heap[sol], heap[enKucuk]) < 0) {
                enKucuk = sol;
            }
            if (sag < boyut && karsilastir(heap[sag], heap[enKucuk]) < 0) {
                enKucuk = sag;
            }
            if (enKucuk != indeks) {
                takas(indeks, enKucuk);
                indeks = enKucuk;
            } else {
                break;
            }
        }
    }

    private void takas(int i, int j) {
        Gorev gecici = heap[i];
        heap[i] = heap[j];
        heap[j] = gecici;
    }

    private int karsilastir(Gorev a, Gorev b) {
        if (onceligeGore) {
            int fark = Integer.compare(a.getOncelik(), b.getOncelik());
            if (fark != 0) {
                return fark;
            }
            fark = tarihKarsilastir(a.getTeslimTarihi(), b.getTeslimTarihi());
            if (fark != 0) {
                return fark;
            }
        } else {
            int fark = tarihKarsilastir(a.getTeslimTarihi(), b.getTeslimTarihi());
            if (fark != 0) {
                return fark;
            }
            fark = Integer.compare(a.getOncelik(), b.getOncelik());
            if (fark != 0) {
                return fark;
            }
        }
        return Integer.compare(a.getGorevNo(), b.getGorevNo());
    }

    private int tarihKarsilastir(LocalDate t1, LocalDate t2) {
        if (t1 == null && t2 == null) {
            return 0;
        }
        if (t1 == null) {
            return 1;
        }
        if (t2 == null) {
            return -1;
        }
        return t1.compareTo(t2);
    }
}
