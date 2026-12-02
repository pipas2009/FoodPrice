import processing.core.PApplet;

public class App extends PApplet {

    public static void main(String[] args) {
        PApplet.main("App");
    }

    GUI gui;

    public void settings(){
        size(1200, 800);
    }

    public void setup(){

        gui = new GUI(this);
    }


    public void draw(){

        background(255);
        gui.display(this);

    }


    public void mousePressed(){

        if(GUI.PANTALLA.LOGIN){

        }

    }
    public void keyPressed(){

        if(key=='1'){
            gui.pantallaActual = GUI.PANTALLA.LOGIN;
        }

    }
}
