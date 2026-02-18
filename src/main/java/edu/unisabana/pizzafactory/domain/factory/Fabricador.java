package edu.unisabana.pizzafactory.domain.factory;

import edu.unisabana.pizzafactory.domain.pizza.Ingrediente;
import edu.unisabana.pizzafactory.domain.pizza.Pizza;
import edu.unisabana.pizzafactory.domain.pizza.Tamano;

public abstract class Fabricador {

    public Pizza ordenarPizza(Ingrediente[] ingredientes, Tamano tamano) {
        Pizza pizza = crearPizza();

        pizza.preparar(ingredientes, tamano);

        return pizza;
    }

    public abstract Pizza crearPizza();

}
