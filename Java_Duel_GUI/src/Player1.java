import javax.swing.*;

public class Player1 {
    private String name;
    private String weapon;
    private int health;

    public Player1(String name, String weapon, int health) {
        this.name = name;
        this.weapon = weapon;
        if (health < 0 || health > 100) {
            this.health = 100;
        } else {
            this.health = health;
        }
    }

    public void damageByGun1(JTextArea textArea) {
        this.health -= 30;
        if (this.health <= 0) this.health = 0;
        textArea.append(name + " got hit by Gun 1. Health reduced by 30. New health: " + this.health + "\n");
        if (this.health == 0) textArea.append(name + " is dead 💀\n");
    }

    public void damageByGun2(JTextArea textArea) {
        this.health -= 50;
        if (this.health <= 0) this.health = 0;
        textArea.append(name + " got hit by Gun 2. Health reduced by 50. New health: " + this.health + "\n");
        if (this.health == 0) textArea.append(name + " is dead 💀\n");
    }

    public void heal(JTextArea textArea) {
        if (this.health <= 0) {
            textArea.append(name + " is dead. Heal not possible.\n");
        } else {
            this.health = 100;
            textArea.append(name + " healed back to full health (100) ❤️\n");
        }
    }

    public String getName() { return name; }
    public String getWeapon() { return weapon; }
    public int getHealth() { return health; }
}
