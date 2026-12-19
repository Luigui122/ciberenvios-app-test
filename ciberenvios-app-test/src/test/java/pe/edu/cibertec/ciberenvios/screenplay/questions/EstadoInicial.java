
package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;

public class EstadoInicial {

    public static Question<String> delEnvio() {
        return actor -> actor.recall("estadoInicial");
    }
}
