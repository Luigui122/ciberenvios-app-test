package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

public class Login {

    public static Question<String> titulo() {
        return Text.of(LoginPage.TITULO).describedAs("el título del login");
    }

    public static Question<String> errorDeUsuario() {
        return Text.of(LoginPage.ERROR_USUARIO).describedAs("el error del usuario");
    }

    public static Question<String> errorDeClave() {
        return Text.of(LoginPage.ERROR_CLAVE).describedAs("el error de la contraseña");
    }

    public static Question<String> errorDeLogin() {
        return Text.of(LoginPage.ERROR_LOGIN).describedAs("el error de credenciales");
    }
}