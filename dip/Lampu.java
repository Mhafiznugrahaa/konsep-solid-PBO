package dip;

public class Lampu implements PerangkatListrik {
    @Override
    public void turnOn() {
        System.out.println("Lampu menyala.");
    }

    @Override
    public void turnOff() {
        System.out.println("Lampu mati.");
    }
}
