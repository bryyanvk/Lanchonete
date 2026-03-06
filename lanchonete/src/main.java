import model.Cliente;
import model.Hamburguer;

public class main {
    public static void main(String[] args){

        Hamburguer hamburguer  = new Hamburguer("pao","hamburguer","Alface","queijo");

        System.out.println(hamburguer.getHamburgao());

    }
}
