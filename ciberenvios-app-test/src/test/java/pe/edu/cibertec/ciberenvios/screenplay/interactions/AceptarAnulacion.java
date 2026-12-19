
package pe.edu.cibertec.ciberenvios.screenplay.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.targets.Target;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AceptarAnulacion implements Interaction {

    private static final Target BOTON_ACEPTAR = Target.the("botón aceptar")
            .locatedBy("//*[@resource-id='android:id/button1']");

    public static AceptarAnulacion delDialogo() {
        return instrumented(AceptarAnulacion.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(BOTON_ACEPTAR, isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(BOTON_ACEPTAR)
        );
    }
}
