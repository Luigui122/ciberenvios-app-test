package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

public class Detalle {

    public static Question<String> estado() {
        return Text.of(DetallePage.ESTADO)
                .describedAs("el estado del envío");
    }

    public static Question<String> codigo() {
        return Text.of(DetallePage.CODIGO)
                .describedAs("el código del envío");
    }
}