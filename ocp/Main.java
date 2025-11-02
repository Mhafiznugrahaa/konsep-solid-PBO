package ocp;

public class Main{
    public static void main(String[] args) {
        PembayaranCustomer pembayaranCustomer = new PembayaranCustomer();
        pembayaranCustomer.menerimaPembayaran();

        TipePembayaran cash = new Cash();
        TipePembayaran debit = new Debit();
        TipePembayaran credit = new Credit();

        cash.memprosesPembayaran();
        debit.memprosesPembayaran();
        credit.memprosesPembayaran();
    }
}