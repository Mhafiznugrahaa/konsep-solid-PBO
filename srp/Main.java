package srp;

public class Main {
    public static void main(String[] args) {
        Persegi persegi = new Persegi(100);
        PenghitungPersegi penghitung = new PenghitungPersegi();

        System.out.println("Luas Persegi: " + penghitung.hitungLuas(persegi));
    }
}