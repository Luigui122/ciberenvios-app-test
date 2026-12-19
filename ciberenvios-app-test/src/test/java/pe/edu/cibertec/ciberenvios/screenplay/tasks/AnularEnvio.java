
package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.AceptarAnulacion;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AnularEnvio implements Task {

    public static AnularEnvio ahora() {
        return instrumented(AnularEnvio.class);
    }

    @Override
    @Step("{0} anula el envío")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(DetallePage.BOTON_ANULAR, isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(DetallePage.BOTON_ANULAR),
                AceptarAnulacion.delDialogo()
        );
    }
}
