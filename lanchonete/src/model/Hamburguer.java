package model;

public class Hamburguer {

    private String Ingrediente1;
    private String Ingrediente2;
    private String Ingrediente3;
    private String Ingrediente4;

    public Hamburguer(String ingrediente1, String ingrediente2, String ingrediente3, String ingrediente4) {
        Ingrediente1 = ingrediente1;
        Ingrediente2 = ingrediente2;
        Ingrediente3 = ingrediente3;
        Ingrediente4 = ingrediente4;
    }
    public String getHamburgao(){
        return Ingrediente1 + " " + Ingrediente2 + " " + Ingrediente3 + " " + Ingrediente4;
    }
}

