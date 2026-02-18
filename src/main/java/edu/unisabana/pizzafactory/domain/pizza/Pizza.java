package edu.unisabana.pizzafactory.domain.pizza;

import edu.unisabana.pizzafactory.consoleview.FactoryAplicado;
import edu.unisabana.pizzafactory.domain.preparacion.amasado.Amasador;
import edu.unisabana.pizzafactory.domain.preparacion.horneado.Horneador;
import edu.unisabana.pizzafactory.domain.preparacion.moldeado.Moldeador;

import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;

public abstract class Pizza {

    public void preparar(Ingrediente[] ingredientes, Tamano tamano) {
        getAmasador().amasar();

        Moldeador moldeador = getMoldeador();

        if (tamano == Tamano.MEDIANO){
            moldeador.moldearPizzaMediana();
        } else if (tamano == Tamano.PEQUENO) {
            moldeador.moldearPizzaPequena();
        }

        aplicarIngredientes(ingredientes);

        getHorneador().hornear();
    }

    private void aplicarIngredientes(Ingrediente[] ingredientes) {
        Logger.getLogger(FactoryAplicado.class.getName())
                .log(Level.INFO, "APLICANDO INGREDIENTES!:{0}", Arrays.toString(ingredientes));

        //CODIGO DE LLAMADO AL MICROCONTROLADOR



    }

    protected abstract Amasador getAmasador();
    protected abstract Moldeador getMoldeador();
    protected abstract Horneador getHorneador();
}

