/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mages;
import com.mycompany.harrypotter.Wizard;
import SpellsInterface.Expelliarmus;

/**
 *
 * @author Estudiantes
 */
public class RonWeasly extends Wizard{
    public RonWeasly(){
        super();
        spellsBehavior = new Expelliarmus();
    }
    
    @Override
    public void display(){
        System.out.println("I'm the Harry Potta best friend");
    }
}
