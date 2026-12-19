package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Inicio;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Login;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IniciarSesion;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class LoginStepDefinitions {

    @When("ingresa con el usuario {string} y la contraseña {string}")
    public void ingresaCon(String usuario, String clave) {
        theActorInTheSpotlight().attemptsTo(
                IniciarSesion.con(usuario, clave)
        );
    }

    @Then("debería ver el saludo {string}")
    public void deberiaVerElSaludo(String saludo) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(InicioPage.SALUDO, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(Inicio.saludo()).isEqualTo(saludo)
        );
    }

    @Then("debería seguir en el login")
    public void deberiaSeguirEnElLogin() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Login.titulo()).isEqualTo("Ingresa a tu cuenta")
        );
    }

    @Then("debería ver el mensaje {string}")
    public void deberiaVerElMensaje(String mensaje) {
        if (mensaje.equals("El usuario es obligatorio")) {
            theActorInTheSpotlight().attemptsTo(
                    WaitUntil.the(LoginPage.ERROR_USUARIO, isVisible()).forNoMoreThan(10).seconds(),
                    Ensure.that(Login.errorDeUsuario()).isEqualTo(mensaje)
            );
        } else if (mensaje.equals("La contraseña es obligatoria")) {
            theActorInTheSpotlight().attemptsTo(
                    WaitUntil.the(LoginPage.ERROR_CLAVE, isVisible()).forNoMoreThan(10).seconds(),
                    Ensure.that(Login.errorDeClave()).isEqualTo(mensaje)
            );
        } else {
            theActorInTheSpotlight().attemptsTo(
                    WaitUntil.the(LoginPage.ERROR_LOGIN, isVisible()).forNoMoreThan(10).seconds(),
                    Ensure.that(Login.errorDeLogin()).isEqualTo(mensaje)
            );
        }
    }
}