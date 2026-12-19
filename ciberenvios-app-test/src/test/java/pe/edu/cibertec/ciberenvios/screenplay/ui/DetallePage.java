
package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class DetallePage {

    public static final Target ESTADO = Target.the("estado del envío")
            .located(AppiumBy.id("lbl_estado"));

    public static final Target CODIGO = Target.the("código del envío")
            .located(AppiumBy.id("lbl_codigo"));

    public static final Target MAPA = Target.the("mapa de la ruta")
            .located(AppiumBy.id("bloque_mapa"));

    public static final Target BOTON_ANULAR = Target.the("botón anular envío")
            .located(AppiumBy.id("btn_anular"));

}
