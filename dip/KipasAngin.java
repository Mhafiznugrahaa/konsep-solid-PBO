package dip;

public class KipasAngin implements PerangkatListrik {
    @Override
    public void turnOn() {
        System.out.println("Kipas angin menyala.");
    }

    @Override
    public void turnOff() {
        System.out.println("Kipas angin mati.");
    }
}
