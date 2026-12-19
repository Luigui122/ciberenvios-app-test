package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistroPage;

import java.util.Map;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarEnvio implements Task {

    private final Map<String, String> datos;

    public RegistrarEnvio(Map<String, String> datos) {
        this.datos = datos;
    }

    public static RegistrarEnvio con(Map<String, String> datos) {
        return instrumented(RegistrarEnvio.class, datos);
    }

    @Override
    @Step("{0} registra un envío")
    public <T extends Actor> void performAs(T actor) {



        actor.attemptsTo(
                Click.on(InicioPage.BOTON_ENVIAR),
                WaitUntil.the(RegistroPage.DESTINO, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistroPage.DESTINO),
                WaitUntil.the(RegistroPage.OPCION_DESTINO.of(datos.get("destino")), isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(RegistroPage.OPCION_DESTINO.of(datos.get("destino"))),
                Enter.theValue(datos.get("peso")).into(RegistroPage.PESO),
                OcultarTeclado.siEstaVisible()
        );

        if (datos.get("servicio").equals("Exprés")) {
            actor.attemptsTo(Click.on(RegistroPage.SERVICIO_EXPRES));
        } else {
            actor.attemptsTo(Click.on(RegistroPage.SERVICIO_ESTANDAR));
        }
        actor.attemptsTo(Click.on(RegistroPage.CONTINUAR));


        actor.attemptsTo(
                WaitUntil.the(RegistroPage.DESTINATARIO, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(datos.get("destinatario")).into(RegistroPage.DESTINATARIO),
                Enter.theValue(datos.get("dni")).into(RegistroPage.DNI),
                Enter.theValue(datos.get("celular")).into(RegistroPage.CELULAR),
                OcultarTeclado.siEstaVisible()
        );

        if (datos.get("entrega").equals("Entrega a domicilio")) {
            actor.attemptsTo(
                    Click.on(RegistroPage.ENTREGA_DOMICILIO),
                    WaitUntil.the(RegistroPage.DIRECCION, isVisible()).forNoMoreThan(10).seconds(),
                    Enter.theValue(datos.get("direccion")).into(RegistroPage.DIRECCION),
                    OcultarTeclado.siEstaVisible()
            );
        } else {
            actor.attemptsTo(Click.on(RegistroPage.ENTREGA_AGENCIA));
        }
        actor.attemptsTo(Click.on(RegistroPage.CONTINUAR));


        actor.attemptsTo(
                WaitUntil.the(RegistroPage.CUPON, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(datos.get("cupon")).into(RegistroPage.CUPON),
                OcultarTeclado.siEstaVisible(),
                Click.on(RegistroPage.APLICAR_CUPON)
        );

        if (datos.get("pago").equals("Yape")) {
            actor.attemptsTo(Click.on(RegistroPage.PAGO_YAPE));
        } else if (datos.get("pago").equals("Tarjeta")) {
            actor.attemptsTo(Click.on(RegistroPage.PAGO_TARJETA));
        } else {
            actor.attemptsTo(Click.on(RegistroPage.PAGO_EFECTIVO));
        }

        actor.attemptsTo(
                Click.on(RegistroPage.CONTINUAR),
                WaitUntil.the(RegistroPage.ACEPTAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistroPage.ACEPTAR)
        );
    }
}