package Pantalles;

import GUI.ArrayButtons;
import GUI.RoundButton;
import GUI.TextField;
import GUI.TextList;
import processing.core.PApplet;

public class SelecciónDieta extends PApplet {
    public static void main(String[] args) {
        PApplet.main("Panatlles.SelecciónDieta");
    }
    RoundButton RB;
    TextList listaDietas;
    TextField cantidad;
    ArrayButtons calcular;
    public void settings() {size(1200,800);}
    public void setup(){
        RB = new RoundButton(this);

        String[] UnitS = {};

        listaDietas = new TextList(this, UnitS, 150, 200, 300, 30);
        cantidad = new TextField(this, 600, 200, 150, 30);
        calcular = new ArrayButtons(this, 1, 600, 300, 150, 40);
    }
    public void draw(){
        RB.display(this);
        listaDietas.display(this);
        cantidad.display(this);
        calcular.display(this);
        RB.display(this);
    }
}
