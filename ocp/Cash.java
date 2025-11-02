package ocp;

public class Cash extends TipePembayaran {
    @Override
    void memprosesPembayaran() {
        System.out.println("Memproses pembayaran dengan uang tunai.");
    }
}