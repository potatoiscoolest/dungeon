//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Random;
public static ArrayList<Item> inventory = new ArrayList<>();
public static ArrayList<Item> shopList = new ArrayList<>();

void main() {
    Enemy currentEnemy = new Goblin();
    Weapon playerWeapon = new Weapon(25, "Sword", 0);
    Armour playerArmour = new Armour(0, "None", 0);
    Shop shop = new Shop();
    Gold gold = new Gold("gold",0);
    Potion potion = new Potion("Health", 0, 0);

    inventory.add(new Weapon(25, "Sword", 0));
    inventory.add(new Weapon(20, "Spiked Club", 0));
    inventory.add(new Weapon(30, "Axe", 0));
    inventory.add(new Armour(3, "Leather Armour", 0));
    inventory.add(new Gold("gold", 0));
    inventory.add(new Potion("Health", 0, 0));
    Player player1 = new Player(0, "Player", 100, playerWeapon, playerArmour, 1, 0);
    Scanner scanner = new Scanner(System.in);
    Random rand = new Random();
    boolean shopAllowed = true;
    int killCount = 0;
    String command;
    int intCommand;
    int enemyType;
    boolean potionUsed = false;
    Cooldown healCD = new Cooldown(0);

    while (true) {
        if (player1.getHealth() <= 0){
            System.out.println("You died.");
            System.exit(0);
        }

        if (currentEnemy.getHealth() <= 0) {
            if (currentEnemy instanceof Troll){
                System.out.println("YOU BEAT THE GAME!");
                System.exit(0);
            }
            killCount += 1;
            shopAllowed = true;
            player1.gainGold(currentEnemy.dropGold(gold));
            enemyType = rand.nextInt(1001);
            if (enemyType >= 0 && enemyType <= 450){
                currentEnemy = new Goblin();
            }
            else if (enemyType >= 451 && enemyType <= 900){
                currentEnemy = new Orc();
            }
            else if (enemyType >= 901){
                currentEnemy = new Troll();
            }
            System.out.println("Kill count: " + killCount);
        }

        if (killCount % 5 == 0 && killCount > 0 && shopAllowed){
            shopAllowed = false;
            shop.generateGoods(gold, shopList);
            shop.generateGoods(gold, shopList);
            shop.generateGoods(gold, shopList);
            System.out.println("Shop list item count: " + shopList.size());

            while (true){
                intCommand = scanner.nextInt();
                if (intCommand == 0){
                    break;
                }

                else if (intCommand >= 1 && intCommand <= 3){
                    shop.buy(inventory, intCommand, shopList, player1);
                }
            }
        }

        shopAllowed = false;

        shopList.clear();

        System.out.println("Player Health: " + player1.getHealth());
        System.out.println("Enemy Health: " + currentEnemy.getHealth());

        command = scanner.next();

        player1.setIsDefending(1);
        switch (command) {
            case "Heal":
                if (healCD.getCooldown() == 0) {
                    healCD.setCooldown(2);
                    player1.heal(10);
                }
                else{
                    System.out.println("You are on a cooldown of " + healCD.getCooldown());
                }
                break;
            case "Attack":
                System.out.println("Player attacks Enemy, deals " + player1.getDamage() + " damage.");
                player1.attack(currentEnemy);
                break;
            case "Defend":
                player1.setIsDefending(2);
                System.out.println("Player is defending");
                break;
            case "Stats":
                player1.displayInventory(inventory);
                break;
            case "Equip":
                player1.displayInventory(inventory);
                intCommand = scanner.nextInt();
                player1.equip(inventory, intCommand);
                break;
            default:
                break;
        }
        if (currentEnemy.getHealth() > 0) {
            currentEnemy.attack(player1);
        }

        player1.heal(2);
        if (healCD.getCooldown() > 0){
            healCD.decrementCooldown();
        }

        player1.potionDuration(potion);

    }
}
