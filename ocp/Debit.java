package ocp;

public class Debit extends TipePembayaran {

    @Override
    public void memprosesPembayaran() {
        System.out.println("Memproses pembayaran dengan kartu debit.");
    }
}
