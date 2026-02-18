package edu.unisabana.pizzafactory.domain.factory;

import edu.unisabana.pizzafactory.domain.pizza.Pizza;
import edu.unisabana.pizzafactory.domain.pizza.pizzadelgada.PizzaDelgada;

public class FabricadorPizzaDelgada extends Fabricador {
    @Override
    public Pizza crearPizza() {
        return new PizzaDelgada();
    }
}
