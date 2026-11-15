package Kelas_terbuka.Latihan_3;

class Hero{

    String name;
    double attackPower, health;

    Hero(String nameInput, double attackPowerInput, double healthInput){
        this.name = nameInput;
        this.attackPower = attackPowerInput;
        this.health = healthInput;
    }

    void attack(Hero enemy){
        System.out.println("\n" + this.name + " attacks " + enemy.name);
        enemy.takeDamage(this.attackPower);
    }

    void takeDamage(double demage){
        System.out.println(this.name + " Recive demage " + demage);
        this.health -= demage;
    }
    void displayHero(){
        System.out.println("Name: " + this.name);
        System.out.println("Attack Power: " + this.attackPower);
        System.out.println("Health: " + this.health);
    }
}