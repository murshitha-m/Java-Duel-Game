import javax.swing.*;

public class Player2 extends Player1 {
    private boolean armour;

    public Player2(String name, String weapon, int health, boolean armour) {
        super(name, weapon, health);
        this.armour = armour;
    }

    @Override
    public void damageByGun1(JTextArea textArea) {
        int damage = armour ? 20 : 30;
        setHealth(getHealth() - damage);
        if (getHealth() <= 0) setHealth(0);

        if (armour) {
            textArea.append(getName() + " (Armour ON) got hit by Gun 1. Damage: 20. New health: " + getHealth() + "\n");
        } else {
            textArea.append(getName() + " got hit by Gun 1. Damage: 30. New health: " + getHealth() + "\n");
        }

        if (getHealth() == 0) textArea.append(getName() + " is dead 💀\n");
    }

    @Override
    public void damageByGun2(JTextArea textArea) {
        int damage = armour ? 40 : 50;
        setHealth(getHealth() - damage);
        if (getHealth() <= 0) setHealth(0);

        if (armour) {
            textArea.append(getName() + " (Armour ON) got hit by Gun 2. Damage: 40. New health: " + getHealth() + "\n");
        } else {
            textArea.append(getName() + " got hit by Gun 2. Damage: 50. New health: " + getHealth() + "\n");
        }

        if (getHealth() == 0) textArea.append(getName() + " is dead 💀\n");
    }

    // Add setters to update health since parent health is private
    private void setHealth(int health) {
        try {
            java.lang.reflect.Field field = Player1.class.getDeclaredField("health");
            field.setAccessible(true);
            field.set(this, health);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
