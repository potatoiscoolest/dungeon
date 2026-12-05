import java.util.Random;
public class Enemy {
    protected int health;
    int damage;
    Random rand = new Random();

    public Enemy(int health,  int damage){
        this.health = health;
        this.damage = damage;
    }

    void attack(Player player){
            player.takeDamage(damage);
    }

    public int getHealth(){
        return health;
    }

    void takeDamage(int damage){
        health -= damage;
    }

    public int dropGold(Gold gold){
        return gold.generateAmt(5, 10);
    }

}
