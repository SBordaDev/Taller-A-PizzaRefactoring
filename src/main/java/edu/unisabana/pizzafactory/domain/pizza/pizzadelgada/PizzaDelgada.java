package edu.unisabana.pizzafactory.domain.pizza.pizzadelgada;

import edu.unisabana.pizzafactory.domain.preparacion.amasado.Amasador;
import edu.unisabana.pizzafactory.domain.preparacion.amasado.AmasadorPizzaDelgada;
import edu.unisabana.pizzafactory.domain.preparacion.horneado.HorneadorPizzaDelgada;
import edu.unisabana.pizzafactory.domain.preparacion.moldeado.MoldeadorPizzaDelgada;
import edu.unisabana.pizzafactory.domain.preparacion.horneado.Horneador;
import edu.unisabana.pizzafactory.domain.preparacion.moldeado.Moldeador;
import edu.unisabana.pizzafactory.domain.pizza.Pizza;

public class PizzaDelgada extends Pizza {
    private Amasador amasador = new AmasadorPizzaDelgada();
    private Moldeador moldeador = new MoldeadorPizzaDelgada();
    private Horneador horneador = new HorneadorPizzaDelgada();


    @Override
    protected Amasador getAmasador() {
        return amasador;
    }

    @Override
    protected Moldeador getMoldeador() {
        return moldeador;
    }

    @Override
    protected Horneador getHorneador() {
        return horneador;
    }
}
