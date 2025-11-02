package ifs;

public class Main{
    public static void main(String[] args){
        Character moskov = new Character();
        Character layla = new Character();
        Building tower1 = new Building();

        moskov.attack();
        layla.move();
        moskov.takeDamage();

        layla.takeDamage();
        tower1.takeDamage();

        
    }
}