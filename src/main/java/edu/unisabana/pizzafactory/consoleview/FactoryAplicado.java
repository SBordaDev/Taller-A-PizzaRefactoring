package edu.unisabana.pizzafactory.consoleview;

import edu.unisabana.pizzafactory.domain.factory.Fabricador;
import edu.unisabana.pizzafactory.domain.pizza.Ingrediente;
import edu.unisabana.pizzafactory.domain.pizza.Pizza;
import edu.unisabana.pizzafactory.domain.pizza.Tamano;
import edu.unisabana.pizzafactory.domain.factory.FabricadorPizzaDelgada;

public class FactoryAplicado {
    public static void main(String[] args) {
        Ingrediente[] ingredientes = new Ingrediente[]{
                new Ingrediente("queso", 1),
                new Ingrediente("jamon", 2)
        };

        Fabricador fabricador = new FabricadorPizzaDelgada();

        Pizza pizza = fabricador.ordenarPizza(ingredientes, Tamano.MEDIANO);
    }
}
