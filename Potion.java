public class Potion extends Item{
    private int duration;
    public Potion(String name, int cost, int duration){
        super(name, cost);
        this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }

    void setDuration(int value){
        this.duration = value;
    }
}
