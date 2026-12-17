package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class DetallePage {
    public static final Target ESTADO = Target.the("estado del envio")
            .located(AppiumBy.id("lbl_estado"));
    public static final Target CODIGO = Target.the("codigo del envio")
            .located(AppiumBy.id("lbl_codigo"));
    public static final Target MAPA = Target.the("mapa de la ruta")
            .located(AppiumBy.id("bloque_mapa"));
    public static final Target BOTON_ANULAR = Target.the("boton anular envio")
            .located(AppiumBy.id("btn_anular"));
    public static final Target ERROR_ANULAR = Target.the("mensaje de error de anulacion")
            .located(AppiumBy.id("err_anular"));
    public static final Target ACEPTAR_DIALOGO = Target.the("boton Aceptar del dialogo")
            .located(AppiumBy.id("android:id/button1"));

}
