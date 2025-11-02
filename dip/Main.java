package dip;

public class Main {
    public static void main(String[] args) {
        
        PerangkatListrik lampu = new Lampu();
        PerangkatListrik kipas = new KipasAngin();

        SoketListrik soket1 = new SoketListrik(lampu);
        SoketListrik soket2 = new SoketListrik(kipas);

        System.out.println("Menyalakan lampu:");
        soket1.onPress();

        System.out.println("Menyalakan kipas angin:");
        soket2.onPress();

        System.out.println("Mematikan lampu:");
        soket1.offPress();

        System.out.println("Mematikan kipas angin:");
        soket2.offPress();
    }
}
