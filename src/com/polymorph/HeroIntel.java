package com.polymorph;

public class HeroIntel extends Hero{
    private String type = "Intel";

    HeroIntel(String nama){
        super(nama);
    }

    @Override
    void display(){
        super.display();
        System.out.println("Hero type\t: " + this.type +"\n");
    }
    
}
