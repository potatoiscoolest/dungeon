import java.util.ArrayList;
import java.util.Random;

public class Shop {
    Random rand = new Random();

    void generateGoods(Gold gold, ArrayList<Item> shopList){
        int itemType = rand.nextInt(1, 3);
        int itemSubType = rand.nextInt(1, 4);

        if (itemType == 1){

            if (itemSubType == 1) {
                Weapon soldWeapon = new Weapon(rand.nextInt(5, 30), "Sword", gold.generateAmt(20, 30));
                shopList.add(soldWeapon);
                System.out.println("█. Weapon name: " + soldWeapon.getName() + "\n   Weapon damage: " + soldWeapon.getDamage() + "\n   Cost: " + soldWeapon.getCost());
            }

            else if (itemSubType == 2){
                Weapon soldWeapon = new Weapon(rand.nextInt(3, 25), "Spiked Club", gold.generateAmt(10, 18));
                shopList.add(soldWeapon);
                System.out.println("█. Weapon name: " + soldWeapon.getName() + "\n   Weapon damage: " + soldWeapon.getDamage() + "\n   Cost: " + soldWeapon.getCost());
            }

            else if (itemSubType == 3){
                Weapon soldWeapon = new Weapon(rand.nextInt(10, 40), "Axe", gold.generateAmt(30, 55));
                shopList.add(soldWeapon);
                System.out.println("█. Weapon name: " + soldWeapon.getName() + "\n   Weapon damage: " + soldWeapon.getDamage() + "\n   Cost: " + soldWeapon.getCost());
            }
        }

        else{
            if (itemSubType == 1) {
                Armour soldArmour = new Armour(rand.nextInt(1, 5), "Leather Armour", gold.generateAmt(40, 50));
                shopList.add(soldArmour);
                System.out.println("█. Armour name: " + soldArmour.getName() + "\n   Armour damage reduction: " + soldArmour.getDmgReduction() + "\n   Cost: " + soldArmour.getCost());
            }

            else if (itemSubType == 2) {
                Armour soldArmour = new Armour(rand.nextInt(4, 10), "Iron Armour", gold.generateAmt(80, 120));
                shopList.add(soldArmour);
                System.out.println("█. Armour name: " + soldArmour.getName() + "\n   Armour damage reduction: " + soldArmour.getDmgReduction() + "\n   Cost: " + soldArmour.getCost());
            }

            else if (itemSubType == 3) {
                Armour soldArmour = new Armour(rand.nextInt(2, 4), "Magic Cloak", gold.generateAmt(50, 65));
                shopList.add(soldArmour);
                System.out.println("█. Armour name: " + soldArmour.getName() + "\n   Armour damage reduction: " + soldArmour.getDmgReduction() + "\n   Cost: " + soldArmour.getCost());
            }
        }
    }

    void buy(ArrayList<Item> inv, int selector, ArrayList<Item> shopList, Player player){
        displayInventory(shopList);

        if (shopList.get(selector - 1) instanceof Weapon){
            Weapon item =  (Weapon) shopList.get(selector - 1);

            if (player.getGold() >= item.getCost()){
                player.gainGold(item.getCost() * -1);
                System.out.println("Successfully bought shop item");
                inv.add(item);
            }
            else{
                System.out.println("Too expensive");
            }
        }

        else if (shopList.get(selector - 1) instanceof Armour){
            Armour item = (Armour) shopList.get(selector - 1);

            if (player.getGold() >= item.getCost()){
                player.gainGold(item.getCost() * -1);
                System.out.println("Successfully bought shop item");
                inv.add(item);
            }
            else{
                System.out.println("Too expensive");
            }
        }
    }

    void displayInventory(ArrayList<Item> inventory){
        for (int i = 0; i < inventory.size(); i++){
            if (inventory.get(i) instanceof Weapon){
                Weapon myWeapon = (Weapon) inventory.get(i);
                System.out.println((i + 1) + ". Weapon name: " + myWeapon.getName() + "\n   Weapon damage: " + myWeapon.getDamage() + "\n   Cost: " + myWeapon.getCost());
            }

            else if (inventory.get(i) instanceof Armour){
                Armour myArmour = (Armour) inventory.get(i);
                System.out.println((i + 1) + ". Armour name: " + myArmour.getName() + "\n   Armour damage reduction: " + myArmour.getDmgReduction() + "\n   Cost: " + myArmour.getCost());
            }

        }
    }
}
