package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class RegistroPage {

    public static final Target DESTINO = Target.the("selector de destino")
            .located(AppiumBy.id("spn_destino"));
    public static final Target OPCION_DESTINO = Target.the("opción de destino {0}")
            .locatedBy("//*[@resource-id='edu.pe.cibertec.ciberenvios:id/lbl_spinner_opcion' and @text='{0}']");
    public static final Target PESO = Target.the("campo peso")
            .located(AppiumBy.id("inp_peso"));
    public static final Target SERVICIO_ESTANDAR = Target.the("servicio estándar")
            .located(AppiumBy.id("opc_estandar"));
    public static final Target SERVICIO_EXPRES = Target.the("servicio exprés")
            .located(AppiumBy.id("opc_expres"));


    public static final Target CONTINUAR = Target.the("botón continuar o pagar")
            .located(AppiumBy.id("btn_continuar"));


    public static final Target DESTINATARIO = Target.the("campo destinatario")
            .located(AppiumBy.id("inp_destinatario"));
    public static final Target DNI = Target.the("campo DNI")
            .located(AppiumBy.id("inp_dni"));
    public static final Target CELULAR = Target.the("campo celular")
            .located(AppiumBy.id("inp_celular"));
    public static final Target ENTREGA_AGENCIA = Target.the("entrega en agencia")
            .located(AppiumBy.id("opc_agencia"));
    public static final Target ENTREGA_DOMICILIO = Target.the("entrega a domicilio")
            .located(AppiumBy.id("opc_domicilio"));
    public static final Target DIRECCION = Target.the("campo dirección")
            .located(AppiumBy.id("inp_direccion"));


    public static final Target CUPON = Target.the("campo cupón")
            .located(AppiumBy.id("inp_cupon"));
    public static final Target APLICAR_CUPON = Target.the("botón aplicar cupón")
            .located(AppiumBy.id("btn_aplicar"));
    public static final Target PAGO_YAPE = Target.the("pago con Yape")
            .located(AppiumBy.id("opc_yape"));
    public static final Target PAGO_TARJETA = Target.the("pago con tarjeta")
            .located(AppiumBy.id("opc_tarjeta"));
    public static final Target PAGO_EFECTIVO = Target.the("pago en efectivo")
            .located(AppiumBy.id("opc_efectivo"));


    public static final Target ACEPTAR = Target.the("botón aceptar del diálogo")
            .located(AppiumBy.id("android:id/button1"));
}