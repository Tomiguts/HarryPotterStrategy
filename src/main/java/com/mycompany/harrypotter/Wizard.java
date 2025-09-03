/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.harrypotter;
import SpellsInterface.SpellsBehavior;

public abstract class Wizard {
    public SpellsBehavior spellsBehavior;
    
    public Wizard() { }
    
    public abstract void display();
    
    public void performSpells(){
        spellsBehavior.spell();
    }
    
    public void setSpellsBehavior (SpellsBehavior sb){
        this.spellsBehavior = sb;
    }
    
}
