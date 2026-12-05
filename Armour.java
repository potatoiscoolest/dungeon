public class Armour extends Item {
    private int dmgReduction;

    public Armour(int dmgReduction, String name, int cost) {
        super(name, cost);
        this.dmgReduction = dmgReduction;
    }

    public int getDmgReduction() {
        return dmgReduction;
    }

}
