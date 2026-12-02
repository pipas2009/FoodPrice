package Pantalles;

import GUI.ArrayButtons;
import GUI.RoundButton;
import processing.core.PApplet;

public class Inicio extends PApplet {

    public static void main(String[] args) {
        PApplet.main("Pantalles.Inicio");
    }
    //Atributs
        RoundButton RB;
        ArrayButtons AB;

    public void settings(){size(1200,800);}
    public void setup(){
        AB= new ArrayButtons(this,4, width/2 - 150, height/2 - 150, 300, 300);
        RB= new RoundButton(this);
    }
    public void draw(){
        AB.display(this);
        RB.display(this);
    }

}
