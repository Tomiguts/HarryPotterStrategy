/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.harrypotter;

import Mages.HarryPotter;
import Mages.HermioneGranger;
import Mages.RonWeasly;
import SpellsInterface.ExpectoPatronum;
import SpellsInterface.Expelliarmus;
import SpellsInterface.OculusReparo;
import SpellsInterface.WingardiumLeviosa;
import java.util.Scanner;

/**
 *
 * @author Estudiantes
 */
public class HowartsTests {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HarryPotter harry = new HarryPotter();
        HermioneGranger hermione = new HermioneGranger();
        RonWeasly ron = new RonWeasly();
        
        System.out.println("Choose which spell variant you want your mage to cast: \n1. The mage's best spell \n2. The second best spell");
        int choice = sc.nextInt();
        switch (choice){
            case 1:
                harry.display();
                //harry.setSpellsBehavior(new ExpectoPatronum());
                harry.performSpells();
                ron.display();
                //ron.setSpellsBehavior(new Expelliarmus());
                ron.performSpells();
                hermione.display();
                //hermione.setSpellsBehavior(new WingardiumLeviosa());
                hermione.performSpells();
                break;
            case 2:
                harry.display();
                harry.setSpellsBehavior(new Expelliarmus());
                harry.performSpells();
                ron.display();
                ron.setSpellsBehavior(new ExpectoPatronum());
                ron.performSpells();
                hermione.display();
                hermione.setSpellsBehavior(new OculusReparo());
                hermione.performSpells();
                break;
        }
    }
}
