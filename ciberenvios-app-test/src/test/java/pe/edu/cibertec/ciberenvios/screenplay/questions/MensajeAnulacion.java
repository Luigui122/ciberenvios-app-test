
package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.questions.Text;

public class MensajeAnulacion {

    private static final Target MENSAJE = Target.the("mensaje de anulación")
            .locatedBy("//*[contains(@text,'Solo se puede anular un envío') or contains(@text,'El envío ya está anulado')]");

    public static Question<String> texto() {
        return Text.of(MENSAJE);
    }
}
