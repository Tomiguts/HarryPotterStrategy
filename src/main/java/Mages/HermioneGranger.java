/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mages;

import SpellsInterface.WingardiumLeviosa;
import com.mycompany.harrypotter.Wizard;

/**
 *
 * @author Estudiantes
 */
public class HermioneGranger extends Wizard{
    public HermioneGranger(){
        super();
        spellsBehavior = new WingardiumLeviosa();
    }
    
    @Override
    public void display(){
        System.out.println("I'm the smartest student in hogwarts");
    }
}
