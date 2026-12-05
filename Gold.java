import java.util.Random;
public class Gold extends Item{
    Random rand = new Random();

    public Gold (String name, int amt){
        super(name, amt);
    }

    public int generateAmt(int lowerBound, int upperBound) {
        return rand.nextInt(lowerBound, upperBound + 1);
    }
}
