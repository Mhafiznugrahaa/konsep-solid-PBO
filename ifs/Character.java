package ifs;

public class Character implements EntityMove, Entity{

    @Override
    public void move() {
        System.out.println("This is move caharacter");
    }

    @Override
    public void attack() {
        System.out.println("This is attack caharacter");
    }

    @Override
    public void takeDamage() {
        System.out.println("This is takeDamage caharacter");
    }

}