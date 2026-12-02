package Pantalles;

import GUI.*;
import processing.core.PApplet;

public class Precios extends PApplet {
    public static void main(String[] args) {
        PApplet.main("Pantalles.Precios");
    }

    RoundButton RB;
    CalendariPlus fechaFinal;
    CalendariPlus fechaInicial;
    TextList ingredientes;
    ArrayButtons consultar;
    String[] ingredients = {"Pa", "Sal"};
    public void settings() {size(1200,800);}
    public void setup(){
        RB= new RoundButton(this);
        fechaInicial = new CalendariPlus(this, 100, 100, 150, 30);
        fechaFinal = new CalendariPlus(this, 300, 100, 150, 30);
        ingredientes = new TextList(this, ingredients, 100, 200, 300, 30);
        consultar = new ArrayButtons(this, 1, 500, 100, 150, 30);
    }
    public void draw(){
        RB.display(this);
        fechaInicial.display(this);
        fechaFinal.display(this);
        ingredientes.display(this);
        consultar.display(this);
    }
}
