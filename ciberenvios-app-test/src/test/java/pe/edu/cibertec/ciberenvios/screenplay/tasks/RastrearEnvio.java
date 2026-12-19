
package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RastrearEnvio implements Task {

    private final String codigo;
    private final boolean volverInicio;

    public RastrearEnvio(String codigo, boolean volverInicio) {
        this.codigo = codigo;
        this.volverInicio = volverInicio;
    }

    public static RastrearEnvio con(String codigo) {
        return instrumented(RastrearEnvio.class, codigo, true);
    }

    public static RastrearEnvio desdeInicio(String codigo) {
        return instrumented(RastrearEnvio.class, codigo, false);
    }

    @Override
    @Step("{0} rastrea el envío {1}")
    public <T extends Actor> void performAs(T actor) {

        if (volverInicio) {
            actor.attemptsTo(
                    Click.on(ConstanciaPage.IR_A_INICIO)
            );
        }

        actor.attemptsTo(
                WaitUntil.the(InicioPage.CODIGO, isVisible())
                        .forNoMoreThan(10).seconds(),

                Enter.theValue(codigo).into(InicioPage.CODIGO),

                OcultarTeclado.siEstaVisible(),

                Click.on(InicioPage.BOTON_RASTREAR),

                WaitUntil.the(DetallePage.ESTADO, isVisible())
                        .forNoMoreThan(15).seconds()
        );
    }
}
