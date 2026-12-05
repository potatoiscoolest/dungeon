public class Cooldown {
    private int cooldown;

    public Cooldown(int cooldown){
        this.cooldown = cooldown;
    }

    void setCooldown(int time){
        cooldown = time;
    }

    void decrementCooldown() {
        cooldown--;
    }

    public int getCooldown() {
        return cooldown;
    }
}
