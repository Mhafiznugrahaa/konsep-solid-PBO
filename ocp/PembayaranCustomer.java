package ocp;
public class PembayaranCustomer {
    void menerimaPembayaran(){
        TipePembayaran pembayaran1 = new Cash();
        pembayaran1.memprosesPembayaran();

        TipePembayaran pembayaran2 = new Debit();
        pembayaran2.memprosesPembayaran();

        TipePembayaran pembayaran3 = new Credit();
        pembayaran3.memprosesPembayaran();
    }
}