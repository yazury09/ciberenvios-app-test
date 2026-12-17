package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class RegistroPage {
    public static final Target SELECTOR_DESTINO = Target.the("selector de destino")
            .located(AppiumBy.id("spn_destino"));
    public static final Target OPCION_DESTINO = Target.the("destino {0}")
            .locatedBy("//*[@text='{0}']");
    public static final Target CAMPO_PESO = Target.the("campo peso")
            .located(AppiumBy.id("inp_peso"));
    public static final Target OPCION = Target.the("opcion {0}")
            .locatedBy("//*[contains(@resource-id,':id/lbl_opcion_titulo') and @text='{0}']");
    public static final Target BOTON_CONTINUAR = Target.the("boton continuar")
            .located(AppiumBy.id("btn_continuar"));
    public static final Target CAMPO_DESTINATARIO = Target.the("campo destinatario")
            .located(AppiumBy.id("inp_destinatario"));
    public static final Target CAMPO_DNI = Target.the("campo DNI")
            .located(AppiumBy.id("inp_dni"));
    public static final Target CAMPO_CELULAR = Target.the("campo celular")
            .located(AppiumBy.id("inp_celular"));
    public static final Target CAMPO_DIRECCION = Target.the("campo direccion")
            .located(AppiumBy.id("inp_direccion"));
    public static final Target CAMPO_CUPON = Target.the("campo cupon")
            .located(AppiumBy.id("inp_cupon"));
    public static final Target BOTON_APLICAR = Target.the("boton aplicar cupon")
            .located(AppiumBy.id("btn_aplicar"));
    public static final Target CUPON_APLICADO = Target.the("etiqueta cupon aplicado")
            .located(AppiumBy.id("lbl_cupon_aplicado"));
    public static final Target ACEPTAR_DIALOGO = Target.the("boton Aceptar del dialogo")
            .located(AppiumBy.id("android:id/button1"));
}
