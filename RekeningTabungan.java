package SIBANK;

// Subclass RekeningTabungan
public class RekeningTabungan extends Rekening {
    private double bunga = 0.02;

    public RekeningTabungan(String namaPemilik, String nomorRekening, double saldo) {
        super(namaPemilik, nomorRekening, saldo);
    }

    // Method menambahkan bunga
    public void tambahBunga() {
        double bonus = getSaldo() * bunga;
        setSaldo(getSaldo() + bonus);
    }
}
