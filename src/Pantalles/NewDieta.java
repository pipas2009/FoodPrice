package Pantalles;

import GUI.ArrayButtons;
import GUI.RoundButton;
import GUI.TextField;
import GUI.TextList;
import processing.core.PApplet;

public class NewDieta extends PApplet {

    public static void main(String[] args) {
        PApplet.main("Panatlles.NewDieta");
    }

    RoundButton RB;
    TextField nombreDieta;
    TextList desplegableDieta;
    ArrayButtons guardar;

    String[] dietas = new String[10];

    public void settings() {size(1200,800);}
    public void setup(){
        RB= new RoundButton(this);
        nombreDieta = new TextField(this, 100, 120, 300, 30);
        desplegableDieta = new TextList(this, dietas, 100, 180, 300, 30);
        guardar = new ArrayButtons(this, 1, width-250, height-100, 150, 50);
    }
    public void draw(){
        RB.display(this);
        nombreDieta.display(this);
        desplegableDieta.update(this);
        desplegableDieta.display(this);
        guardar.display(this);
    }
}
