package dip;

public class SoketListrik {
    private PerangkatListrik perangkat;

    public SoketListrik(PerangkatListrik perangkat) {
        this.perangkat = perangkat;
    }

    public void onPress() {
        perangkat.turnOn();
    }

    public void offPress() {
        perangkat.turnOff();
    }
}
