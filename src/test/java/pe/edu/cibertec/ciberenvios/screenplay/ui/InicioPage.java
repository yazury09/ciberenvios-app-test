package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class InicioPage {
    public static final Target SALUDO = Target.the("saludo")
            .located(AppiumBy.id("lbl_bienvenida"));
}
