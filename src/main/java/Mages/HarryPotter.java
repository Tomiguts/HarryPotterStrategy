/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mages;

import com.mycompany.harrypotter.Wizard;
import SpellsInterface.ExpectoPatronum;
/**
 *
 * @author Estudiantes
 */
public class HarryPotter extends Wizard {
    public HarryPotter (){
        super();
        spellsBehavior = new ExpectoPatronum();
    }

    @Override
    public void display() {
        System.out.println("I'm the prophecy kid");
    }
    
    
}
