package Pantalles;

import GUI.ArrayButtons;
import GUI.RoundButton;
import GUI.TextField;
import processing.core.PApplet;

public class SelecciónIngrediente extends PApplet {


    public static void main(String[] args) {
        PApplet.main("Panatlles.SelecciónIngrediente");
    }

    RoundButton RB;
    ArrayButtons ingredients;
    TextField cantidad;
    ArrayButtons calcular;


    public void settings() {size(1200,800);}
    public void setup(){
        RB= new RoundButton(this);
        ingredients = new ArrayButtons(this, 6, 150, 150, 600, 300);
        cantidad = new TextField(this, width-300, 250, 150, 30);
        calcular = new ArrayButtons(this, 1, width-300, 350, 150, 40);
    }
    public void draw(){
        RB.display(this);
        ingredients.display(this);
        cantidad.display(this);
        calcular.display(this);
    }
}
