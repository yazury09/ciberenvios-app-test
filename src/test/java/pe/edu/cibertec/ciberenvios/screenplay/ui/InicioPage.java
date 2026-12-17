package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class InicioPage {
    public static final Target SALUDO = Target.the("saludo")
            .located(AppiumBy.id("lbl_bienvenida"));
    public static final Target BOTON_ENVIAR = Target.the("boton enviar paquete")
            .located(AppiumBy.id("btn_enviar"));
    public static final Target CAMPO_CODIGO = Target.the("campo codigo de envio")
            .located(AppiumBy.id("inp_codigo"));
    public static final Target BOTON_RASTREAR = Target.the("boton rastrear")
            .located(AppiumBy.id("btn_rastrear"));
}
