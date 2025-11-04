package com.murshitha;

public class Player2 extends Player1{
    //private int health;
    private boolean armour;

    public Player2(String name, String weapon, int health,boolean armour) {
        super(name, weapon, health);
        //this.health = health;
        this.armour = armour;
    }

    @Override
    public void damageByGun1() {
        if(armour){
            setHealth(getHealth() - 20);
            if(getHealth() <= 0) setHealth(0);
            System.out.println(getName()+"(Armour is on). Got hit by gun 1. Health is reduced by 20. New health is "+getHealth());
        }
        if(!armour){
            setHealth(getHealth() - 30);
            if(getHealth() <= 0) setHealth(0);
            System.out.println(getName()+"(Armour is off). Got hit by gun 1. Health is reduced by 30. New health is "+getHealth());
        }
        if(getHealth()==0){
            System.out.println(getName()+ " is dead");
        }

    }

    @Override
    public void heal() {
        super.heal();
    }

    @Override
    public void damageByGun2() {
        if(armour){
            setHealth(getHealth()-40);
            if(getHealth()<=0) setHealth(0);
            System.out.println(getName()+" (Armour is on). Got hit by gun 1. Health is reduced by 40. New health is "+getHealth());
        }
        if(!armour){
            setHealth(getHealth() - 50);
            if(getHealth() <= 0) setHealth(0);
            System.out.println(getName()+" (Armour is off). Got hit by gun 1. Health is reduced by 50. New health is "+getHealth());
        }
        if(getHealth()==0){
            System.out.println(getName()+ " is dead");
        }
    }

    }

