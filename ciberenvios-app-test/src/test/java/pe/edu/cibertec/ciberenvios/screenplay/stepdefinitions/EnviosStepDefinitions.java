package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;

import pe.edu.cibertec.ciberenvios.screenplay.questions.Constancia;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Detalle;

import pe.edu.cibertec.ciberenvios.screenplay.tasks.AbrirCiberEnvios;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IniciarSesion;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RegistrarEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;

import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

import java.util.Map;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class EnviosStepDefinitions {

    @Given("que {actor} ingresó a CiberEnvíos")
    public void ingresoACiberEnvios(Actor actor) {

        actor.attemptsTo(
                AbrirCiberEnvios.enElLogin(),
                IniciarSesion.con("ana", "Cibertec123"),
                WaitUntil.the(InicioPage.SALUDO, isVisible())
                        .forNoMoreThan(10).seconds()
        );
    }

    @When("registra un envío con los siguientes datos")
    public void registraUnEnvio(DataTable tabla) {

        Map<String, String> datos =
                tabla.asMap(String.class, String.class);

        theActorInTheSpotlight().attemptsTo(
                RegistrarEnvio.con(datos)
        );
    }

    @Then("debería recibir una constancia por {string}")
    public void deberiaRecibirConstancia(String monto) {

        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(ConstanciaPage.MONTO, isVisible())
                        .forNoMoreThan(15).seconds(),

                Ensure.that(Constancia.monto()).isEqualTo(monto)
        );

        String codigo = theActorInTheSpotlight()
                .asksFor(Constancia.codigo());

        theActorInTheSpotlight().remember("codigo", codigo);
    }

    @When("rastrea el envío con el código recibido")
    public void rastreaElEnvio() {

        String codigo = theActorInTheSpotlight()
                .recall("codigo");

        theActorInTheSpotlight().attemptsTo(
                RastrearEnvio.con(codigo)
        );
    }

    @Then("el envío debería estar {string}")
    public void elEnvioDeberiaEstar(String estado) {

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Detalle.estado()).isEqualTo(estado)
        );
    }

    @Then("el detalle debería mostrar el código de la constancia")
    public void elDetalleMuestraElCodigo() {

        String codigo = theActorInTheSpotlight()
                .recall("codigo");

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Detalle.codigo()).isEqualTo(codigo)
        );
    }

    @Then("debería ver el mapa de la ruta")
    public void deberiaVerElMapa() {

        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DetallePage.MAPA, isVisible())
                        .forNoMoreThan(15).seconds(),

                Ensure.that(DetallePage.MAPA).isDisplayed()
        );
    }
}