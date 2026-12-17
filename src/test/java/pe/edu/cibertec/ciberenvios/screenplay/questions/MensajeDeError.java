package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

public class MensajeDeError {
    public static Question<String> deLogin() {
        return Text.of(LoginPage.MENSAJE_ERROR).describedAs("el mensaje de error del login");
    }
}
