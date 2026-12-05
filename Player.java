import java.util.ArrayList;
import java.util.Scanner;

public class Player {
    private int health;
    private String name;
    private Weapon weapon;
    private Armour armour;
    private int isDefending;
    private int gold;
    private int extraDmg;

    public Player(int extraDmg, String name, int health, Weapon weapon, Armour armour, int isDefending, int gold){
        this.name = name;
        this.health = health;
        this.weapon = weapon;
        this.armour = armour;
        this.isDefending = isDefending;
        this.gold = gold;
        this.extraDmg = extraDmg;
    }


    void heal(int healthAdded){
        health += healthAdded;

        if (health > 100){
            health = 100;
        }

        else if (health < 0){
            health = 0;
        }

        System.out.println(name + " is now at " + health + " out of 100 health points.");
    }

    public int getDamage(){
        return weapon.getDamage();
    }

    void attack(Enemy enemy){
        enemy.takeDamage(weapon.getDamage() + extraDmg);
    }

    void displayInventory(ArrayList<Item> inventory){
        for (int i = 0; i < inventory.size(); i++){
            if (inventory.get(i) instanceof Weapon){
                Weapon myWeapon = (Weapon) inventory.get(i);
                System.out.println((i + 1) + ". Weapon name: " + myWeapon.getName() + "\n   Weapon damage: " + myWeapon.getDamage());
            }

            else if (inventory.get(i) instanceof Armour){
                Armour myArmour = (Armour) inventory.get(i);
                System.out.println((i + 1) + ". Armour name: " + myArmour.getName() + "\n   Armour damage reduction: " + myArmour.getDmgReduction());
            }

            else if (inventory.get(i) instanceof Potion){
                Potion myPotion = (Potion) inventory.get(i);
                System.out.println((i + 1) + ". Potion effect: " + myPotion.getName());
            }
        }
    }

    void takeDamage(int damage){
        if ((damage - armour.getDmgReduction()) / isDefending > 0) {
            System.out.println("Enemy attacks, deals " + (damage - armour.getDmgReduction()) / isDefending + " damage.");
            health -= (damage - armour.getDmgReduction()) / isDefending;
        }
    }

    public int getHealth(){
        return health;
    }

    void equip(ArrayList<Item> inv, int selector) {

        if (selector <= inv.size() && selector > 0){

            if (inv.get(selector - 1) instanceof Weapon){
                this.weapon =  (Weapon) inv.get(selector - 1);
            }

            else if (inv.get(selector - 1) instanceof Armour){
                this.armour = (Armour) inv.get(selector - 1);
            }

            else if (inv.get(selector - 1) instanceof Potion){
                Potion myPotion = (Potion) inv.get(selector - 1);
                inv.remove(selector - 1);
                if (myPotion.getName().equals("Health")){
                    heal(100);
                }

                else if (myPotion.getName().equals("Damage")){
                    extraDmg = 7;
                    myPotion.setDuration(3);
                }
            }
        }
    }

    void setIsDefending(int isDefending){
        this.isDefending = isDefending;
    }

    void gainGold(int goldAmt){
        this.gold += goldAmt;
    }

    public int getGold() {
        return gold;
    }

    void setExtraDmg(int value){
        this.extraDmg = value;
    }

    void potionDuration(Potion potion){
        if (potion.getDuration() == 0 && potion.getName().equals("Damage")){
            setExtraDmg(0);
        }

        else if (potion.getDuration() > 0 && potion.getName().equals("Damage")){
            potion.setDuration(potion.getDuration() - 1);
        }
    }
}
