package com.polymorph;

public class Hero{
    private String nama;

    Hero(String nama){
        this.nama = nama;
    }

    void display(){
        System.out.println("Hero's name\t: " + this.nama);
    }

    void attack(Hero enemy){
        System.out.println("Menyerang");
    }
}