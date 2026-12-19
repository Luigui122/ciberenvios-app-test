package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class InicioPage {

    public static final Target SALUDO = Target.the("saludo de bienvenida")
            .located(AppiumBy.id("lbl_bienvenida"));

    public static final Target CODIGO = Target.the("campo código de envío")
            .located(AppiumBy.id("inp_codigo"));

    public static final Target BOTON_RASTREAR = Target.the("botón rastrear")
            .located(AppiumBy.id("btn_rastrear"));

    public static final Target BOTON_ENVIAR = Target.the("botón enviar paquete")
            .located(AppiumBy.id("btn_enviar"));
}