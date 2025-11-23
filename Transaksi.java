package SIBANK;

// Class relasi yang menggunakan objek Rekening (Association)
public class Transaksi {
    private Rekening rekening;

    public Transaksi(Rekening rekening) {
        this.rekening = rekening;
    }

    public void setor(double jumlah) {
        rekening.setor(jumlah);
    }

    public void tarik(double jumlah) {
        rekening.tarik(jumlah);
    }

    public void cek() {
        rekening.infoRekening();
    }
}
