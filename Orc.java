public class Orc extends Enemy {
    public  Orc(){
        super(30, 10);
    }

    @Override
    void attack(Player player){
        double modifier = Math.random();
        if (modifier >= 0.8){
            player.takeDamage(damage + 5);
        }

        else{
            super.attack(player);
        }
    }
}
