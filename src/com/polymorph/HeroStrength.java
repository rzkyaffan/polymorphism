package com.polymorph;

public class HeroStrength extends Hero {
    private String type = "Strength";

    HeroStrength(String nama){
        super(nama); 
    }

    @Override
    void display(){
        super.display();
        System.out.println("Hero type\t: " + this.type +"\n");
    }
}
