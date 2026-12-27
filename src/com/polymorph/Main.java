package com.polymorph;

public class Main {
    public static void main(String[] args){
        Hero hero1 = new Hero("Kucup Marucup");
        HeroStrength hero2 = new HeroStrength("Otongs");
        
        

        //Polymorpic 
        Hero hero3 = new HeroStrength("Maria");
       

        HeroIntel hero4 = new HeroIntel("Mahmud");

        HeroAgility hero5 = new HeroAgility("Ujang");
        hero5.showOut();    //Ini bisa keluar KALO DI SINI, Kalo coba masukin di ARRAY HERO.. ini akan eror karena method show out hanya ada di kelas HeroAgility.

        // Hero hero5 = new HeroAgility("Ujang");
        // hero5.showOut();     (Ini ga akan keluar, eror)

        //HeroIntel is-a hero, tetapi Hero blm pasti HeroIntel.
        // HeroIntel hero4 = new Hero("Ma'mad");
        // hero4.display();

        //Bisa dipake untuk arraylist
        Hero [] kumpulanHero = new Hero[5];
        kumpulanHero[0] = hero1;
        kumpulanHero[1] = hero2;
        kumpulanHero[2] = hero3;
        kumpulanHero[3] = hero4;
        kumpulanHero[4] = hero5; //Casting typenya dari hero agility ke Hero



        for(Hero k : kumpulanHero){
            k.display();
        }

        //Panggil hero5 di sini coba, pasti eror.. karena dia dianggap tipenya hero, bukan lagi hero agility
        // kumpulanHero[4].showOut();  || The method showOut() is undefined for the type Hero || 

        //Aplikasinya
        hero1.attack(hero3);
        hero1.attack(hero2);
        hero1.attack(hero5);
    }
}
