package Pantalles;

import GUI.*;
import processing.core.PApplet;

public class Ajustes extends PApplet {
    public static void main(String[] args) {
        PApplet.main("Pantalles.Ajustes");
    }

    RoundButton RB;
    TextField tf1;
    TextField tf2;
    TextField tf3;

    TextList tl1;
    TextList tl2;
    TextList tl3;

    ArrayButtons guardar;

    public void settings() {size(1200,800);}
    public void setup(){
        RB= new RoundButton(this);
        tf1 = new TextField(this,150,200,300,30);
        tf2 = new TextField(this,150,250,300,30);
        tf3 = new TextField(this,150,300,300,30);

        String[] UnitS = {};

        tl1 = new TextList(this,UnitS,700,200,200,30);
        tl2 = new TextList(this,UnitS,700,250,200,30);
        tl3 = new TextList(this,UnitS,700,300,200,30);

        guardar = new ArrayButtons(this, 1, width/2-100, height-100, 200, 40);
    }
    public void draw(){
        RB.display(this);
        tf1.display(this);
        tf2.display(this);
        tf3.display(this);

        tl1.display(this);
        tl2.display(this);
        tl3.display(this);

        guardar.display(this);
    }
}
