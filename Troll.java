public class Troll extends Enemy {
    public Troll() {
        super(200, 20);
    }

    @Override
    public int dropGold(Gold gold){
        return gold.generateAmt(30, 50);
    }
}
