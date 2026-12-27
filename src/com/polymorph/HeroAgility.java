package com.polymorph;

public class HeroAgility extends Hero{
    private String type = "Agility";

    HeroAgility(String nama){
        super(nama);
    }

     @Override
    void display(){
        super.display();
        System.out.println("Hero type\t: " + this.type +"\n");
    }

    void showOut(){
        System.out.println("Saya hero agility");
    }
}
