package Pantalles;

import GUI.ArrayButtons;
import GUI.RoundButton;
import GUI.TextField;
import processing.core.PApplet;

public class LogInScreen extends PApplet{
 public static void main(String[] args) {
     PApplet.main("Pantalles.LogInScreen");
 }
    RoundButton RB;
    TextField usuari;
    TextField contrasenya;
    ArrayButtons botons;
    float x=width/2;
    float y=height/2;
    float h=20;
    float w=500;


    public void settings(){size(1200,800);}
    public void setup(){
        usuari = new TextField(this, width/2 - 250, height/2 - 60, 500, 30);
        contrasenya = new TextField(this, width/2 - 250, height/2, 500, 30);
        botons = new ArrayButtons(this, 2, width/2 - 250, height/2 + 50, 500, 30);
        this.RB= new RoundButton(this);
    }
    public void draw(){
        usuari.display(this);
        contrasenya.display(this);
        botons.display(this);
        RB.display(this);
    }
}
