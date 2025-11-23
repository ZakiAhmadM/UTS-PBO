package SIBANK;

// Subclass RekeningGiro
public class RekeningGiro extends Rekening {
    private double biayaAdmin = 5000;

    public RekeningGiro(String namaPemilik, String nomorRekening, double saldo) {
        super(namaPemilik, nomorRekening, saldo);
    }

    // Method pemotongan biaya administrasi
    public void potongAdministrasi() {
        setSaldo(getSaldo() - biayaAdmin);
    }
}