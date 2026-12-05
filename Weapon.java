public class Weapon extends Item{
    private int damage;

    public Weapon(int damage, String name, int cost){
        super(name, cost);
        this.damage = damage;
    }

    public int getDamage() {
        return damage;
    }

}
