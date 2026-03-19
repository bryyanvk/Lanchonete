import model.Cliente;
import model.Hamburguer;
import model.Pedido;

import java.util.ArrayList;
import java.util.List;

public class main {
    public static void main(String[] args){

        ArrayList<String> ingredientelist = new ArrayList<String>();
        ingredientelist.add("pao");
        ingredientelist.add("ovo");
        ingredientelist.add("alface");
        ingredientelist.add("bacon");
        ingredientelist.add("tomate");
        ingredientelist.add("hamburguer");

        Cliente cliente = new Cliente("Bryan","Leandro");
        Hamburguer hamburguer  = new Hamburguer(ingredientelist);

        Pedido pedido1 = new Pedido(cliente, hamburguer);

        System.out.println(pedido1.getTotal());


    }
}
