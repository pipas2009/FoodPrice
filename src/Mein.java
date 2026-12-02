import processing.core.PApplet;

public class Mein extends PApplet {

    Colors appColors;
    Fonts font1;

    public static void main(String[] args) {
        PApplet.main("Mein");
    }

    public void settings(){
        size(800,800);
    }
    public void setup(){

        appColors= new Colors(this);
        font1= new Fonts(this);
    }

    public void draw(){
        background(255);

        appColors.displayColors(this,100,100,width-200);
        font1.displayFonts(this, 500,500, 14);
    }
}
