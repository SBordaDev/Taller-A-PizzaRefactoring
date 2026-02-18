
package edu.unisabana.pizzafactory.domain.preparacion.horneado;

import edu.unisabana.pizzafactory.domain.preparacion.amasado.AmasadorPizzaDelgada;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author cesarvefe
 */
public class HorneadorPizzaDelgada implements Horneador {

    public void hornear() {
        Logger.getLogger(AmasadorPizzaDelgada.class.getName())
            .log(Level.INFO, "[~~] Horneando la pizza delgada con masa convencional.");

        //CODIGO DE LLAMADO AL MICROCONTROLADOR
    }
    
}
