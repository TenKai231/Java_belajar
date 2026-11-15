package Kelas_terbuka.Latihan_3;

public class HeroStrength extends Hero {
    String type = "Strength";
// Sub class constructor 
    HeroStrength(String nameInput, double attackPowerInput, double HealthInput){
        super(nameInput, attackPowerInput, HealthInput);
    }
    @Override
    void displayHero(){
        super.displayHero();
        System.out.println("Type: " + this.type);
    }

    @Override
    void takeDamage(double damage){
        System.out.println(this.name + "Recive Half damage " + damage + "->" + damage/2);
        this.health -= damage/2;
    }

}