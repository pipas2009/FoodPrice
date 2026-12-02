import processing.core.PApplet;

import GUI.RoundButton;
import GUI.TextField;
import GUI.TextList;
import GUI.ArrayButtons;
import GUI.CalendariPlus;


public class GUI {

    public enum PANTALLA {LOGIN, INICIO, AJUSTES, NEWDIETA, DIETASELECTION, INGREDIENTESSELECTION, PRECIOS};
    public PANTALLA pantallaActual;

    Colors colors;
    Fonts fonts;

    // Elementos LOGIN
    RoundButton RB1;
    TextField usuari;
    TextField contrasenya;
    ArrayButtons botons;

    // ELEMENTOS INICIO
    RoundButton RB2;
    ArrayButtons AB;

    //ELEMENTOS AJUSTES
    RoundButton RB3;
    TextField tf1;
    TextField tf2;
    TextField tf3;

    TextList tl1;
    TextList tl2;
    TextList tl3;
    ArrayButtons guardar2;

    //ELEMENTOS NEWDIETA
    RoundButton RB4;
    TextField nombreDieta;
    TextList desplegableDieta;
    ArrayButtons guardar3;

    String[] dietas = new String[10];

    //ELEMENTOS DIETASELECTION

    //ELEMENTOS INGRDIENTESSELECTION

    //ELEMENTOS PRECIOS
    RoundButton RB7;
    CalendariPlus fechaFinal;
    CalendariPlus fechaInicial;
    TextList ingredientes;
    ArrayButtons consultar;
    String[] ingredients = {"Pa", "Sal"};

    public GUI(PApplet p5){
        this.colors = new Colors(p5);
        this.fonts = new Fonts(p5);
        this.pantallaActual = PANTALLA.LOGIN;

        // Crea elementos LOGIN
        usuari = new TextField(p5, p5.width/2 - 250, p5.height/2 - 60, 500, 30);
        contrasenya = new TextField(p5, p5.width/2 - 250, p5.height/2, 500, 30);
        botons = new ArrayButtons(p5, 2, p5.width/2 - 250, p5.height/2 + 50, 500, 30);
        this.RB1= new RoundButton(p5);

        //Crea elementos Inicio
        AB= new ArrayButtons(p5,4, p5.width/2 - 150, p5.height/2 - 150, 300, 300);
        RB2= new RoundButton(p5);

        //Crea elementos Ajustes
        RB3= new RoundButton(p5);
        tf1 = new TextField(p5,150,200,300,30);
        tf2 = new TextField(p5,150,250,300,30);
        tf3 = new TextField(p5,150,300,300,30);

        String[] UnitS = {};

        tl1 = new TextList(p5,UnitS,700,200,200,30);
        tl2 = new TextList(p5,UnitS,700,250,200,30);
        tl3 = new TextList(p5,UnitS,700,300,200,30);

        guardar2 = new ArrayButtons(p5, 1, p5.width/2-100, p5.height-100, 200, 40);

        //Crea elementos NewDieta
        RB4= new RoundButton(p5);
        nombreDieta = new TextField(p5, 100, 120, 300, 30);
        desplegableDieta = new TextList(p5, dietas, 100, 180, 300, 30);
        guardar3 = new ArrayButtons(p5, 1, p5.width-250, p5.height-100, 150, 50);

        //Crea elementos IngredientsSelection
        //Crea elementos DietaSelection
        //Crea elementos Preu
        RB7= new RoundButton(p5);
        fechaInicial = new CalendariPlus(p5, 100, 100, 150, 30);
        fechaFinal = new CalendariPlus(p5, 300, 100, 150, 30);
        ingredientes = new TextList(p5, ingredients, 100, 200, 300, 30);
        consultar = new ArrayButtons(p5, 1, 500, 100, 150, 30);
    }

    public void display(PApplet p5){

        switch(pantallaActual){
            case INICIO: dibujaPantallaInicio(p5); break;
            case LOGIN: dibujaPantallaLogin(p5); break;
            case AJUSTES: dibujaPantallaAjustes(p5); break;
            case NEWDIETA: dibujaPantallaNewDieta(p5); break;
            case DIETASELECTION: dibujaPantallaDestaSelection(p5); break;
            case INGREDIENTESSELECTION: dibujaPantallaIngredienteSelection(p5); break;
            case PRECIOS: dibujaPrecios(p5); break;
        }

        p5.fill(0);
        p5.text(pantallaActual.toString(), 10, 10);
    }

    public void dibujaPantallaInicio(PApplet p5){
        AB.display(p5);
        RB2.display(p5);
    }

    public void dibujaPantallaLogin(PApplet p5){
        usuari.display(p5);
        contrasenya.display(p5);
        botons.display(p5);
        RB1.display(p5);
    }

    public void dibujaPantallaAjustes(PApplet p5){
        RB3.display(p5);
        tf1.display(p5);
        tf2.display(p5);
        tf3.display(p5);

        tl1.display(p5);
        tl2.display(p5);
        tl3.display(p5);

        guardar2.display(p5);
    }

    public void dibujaPantallaNewDieta(PApplet p5){
        RB4.display(p5);
        nombreDieta.display(p5);
        desplegableDieta.update(p5);
        desplegableDieta.display(p5);
        guardar3.display(p5);
    }

    public void dibujaPantallaDestaSelection(PApplet p5){

    }
    public void dibujaPantallaIngredienteSelection(PApplet p5){

    }

    public void dibujaPrecios(PApplet p5){
        RB7.display(p5);
        fechaInicial.display(p5);
        fechaFinal.display(p5);
        ingredientes.display(p5);
        consultar.display(p5);
    }




}
