package ocp;

public class Credit extends TipePembayaran{
    @Override
    void memprosesPembayaran() {
        System.out.println("Memproses pembayaran dengan Credit Card");
    }
}