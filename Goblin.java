public class Goblin extends Enemy{
    public  Goblin(){
        super(50, 5);
    }

    @Override
    void attack(Player player){
        super.attack(player);
        double modifier = Math.random();
        if (modifier >= 0.8){
            player.takeDamage(damage);
        }
    }
}
