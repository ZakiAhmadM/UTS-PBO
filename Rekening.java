package SIBANK;

// Superclass Rekening
public class Rekening {
    // Atribut private (Encapsulation)
    private String namaPemilik;
    private String nomorRekening;
    private double saldo;

    // Constructor berparameter
    public Rekening(String namaPemilik, String nomorRekening, double saldo) {
        this.namaPemilik = namaPemilik;
        this.nomorRekening = nomorRekening;
        this.saldo = saldo;
    }

    // Method setor saldo
    public void setor(double jumlah) {
        saldo += jumlah;
    }

    // Method tarik saldo
    public boolean tarik(double jumlah) {
        if (saldo >= jumlah) {
            saldo -= jumlah;
            return true;
        }
        return false;
    }

    // Getter & Setter
    public String getNamaPemilik() { return namaPemilik; }
    public void setNamaPemilik(String namaPemilik) { this.namaPemilik = namaPemilik; }
    public String getNomorRekening() { return nomorRekening; }
    public void setNomorRekening(String nomorRekening) { this.nomorRekening = nomorRekening; }
    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }

    // Method informasi rekening
    public void infoRekening() {
        System.out.println("Pemilik      : " + namaPemilik);
        System.out.println("No Rekening  : " + nomorRekening);
        System.out.println("Saldo        : " + saldo);
    }
}
