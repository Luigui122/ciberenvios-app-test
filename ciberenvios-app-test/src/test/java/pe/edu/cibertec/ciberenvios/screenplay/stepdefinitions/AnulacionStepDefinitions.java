
package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import net.serenitybdd.screenplay.ensure.Ensure;

import pe.edu.cibertec.ciberenvios.screenplay.questions.Detalle;
import pe.edu.cibertec.ciberenvios.screenplay.questions.EstadoInicial;
import pe.edu.cibertec.ciberenvios.screenplay.questions.MensajeAnulacion;

import pe.edu.cibertec.ciberenvios.screenplay.tasks.AnularEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IntentarAnularEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class AnulacionStepDefinitions {

    @When("anula el envío aceptando el diálogo")
    public void anulaElEnvioAceptandoDialogo() {
        theActorInTheSpotlight().attemptsTo(
                AnularEnvio.ahora()
        );
    }

    @When("rastrea el envío con el código {string}")
    public void rastreaEnvioConCodigo(String codigo) {
        theActorInTheSpotlight().attemptsTo(
                RastrearEnvio.desdeInicio(codigo)
        );
    }

    @Then("debería registrar su estado actual")
    public void registraEstadoActual() {
        String estado = theActorInTheSpotlight().asksFor(
                Detalle.estado()
        );

        theActorInTheSpotlight().remember("estadoInicial", estado);
    }

    @When("intenta anular el envío")
    public void intentaAnularElEnvio() {
        theActorInTheSpotlight().attemptsTo(
                IntentarAnularEnvio.ahora()
        );
    }

    @Then("debería ver el mensaje de anulación {string}")
    public void verificaMensajeAnulacion(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(MensajeAnulacion.texto())
                        .isEqualTo(mensaje)
        );
    }
    @Then("el estado del envío debería mantenerse sin cambios")
    public void verificaEstadoSinCambios() {

        String estadoInicial = theActorInTheSpotlight()
                .recall("estadoInicial");

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Detalle.estado())
                        .isEqualTo(estadoInicial)
        );
    }
}
