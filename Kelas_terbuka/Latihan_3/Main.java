package Kelas_terbuka.Latihan_3;

public class Main {
    public static void main(String[] args){
        Hero hero1 = new Hero("Wahyu", 10.0, 10.0);
        Hero hero2 = new Hero("Rizky", 5.0, 10.0);
        hero1.displayHero();
        hero2.displayHero();

        hero1.attack(hero2);
        hero2.attack(hero1);
        hero1.displayHero();
        hero2.displayHero();
    }
}
