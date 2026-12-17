package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.conditions.Check;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.DesplazarHasta;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistroPage;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarEnvio implements Task {
    public static final String CODIGO_ENVIO = "codigoEnvio";

    private final Envio envio;

    public RegistrarEnvio(Envio envio) {
        this.envio = envio;
    }

    public static RegistrarEnvio con(Envio envio) {
        return instrumented(RegistrarEnvio.class, envio);
    }

    @Override
    @Step("{0} registra un envío a #envio")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(InicioPage.BOTON_ENVIAR),
                WaitUntil.the(RegistroPage.CAMPO_PESO, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistroPage.SELECTOR_DESTINO),
                WaitUntil.the(RegistroPage.OPCION_DESTINO.of(envio.destino()), isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(RegistroPage.OPCION_DESTINO.of(envio.destino())),
                Enter.theValue(envio.peso()).into(RegistroPage.CAMPO_PESO),
                OcultarTeclado.siEstaVisible(),
                DesplazarHasta.elElemento("opc_expres"),
                Click.on(RegistroPage.OPCION.of(envio.servicio())),
                Click.on(RegistroPage.BOTON_CONTINUAR)
        );

        actor.attemptsTo(
                WaitUntil.the(RegistroPage.CAMPO_DESTINATARIO, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(envio.destinatario()).into(RegistroPage.CAMPO_DESTINATARIO),
                Enter.theValue(envio.dni()).into(RegistroPage.CAMPO_DNI),
                Enter.theValue(envio.celular()).into(RegistroPage.CAMPO_CELULAR),
                OcultarTeclado.siEstaVisible(),
                DesplazarHasta.elElemento("opc_domicilio"),
                Click.on(RegistroPage.OPCION.of(envio.entrega())),
                Check.whether(envio.entrega().equals("Entrega a domicilio")).andIfSo(
                        WaitUntil.the(RegistroPage.CAMPO_DIRECCION, isVisible()).forNoMoreThan(10).seconds(),
                        Enter.theValue(envio.direccion()).into(RegistroPage.CAMPO_DIRECCION),
                        OcultarTeclado.siEstaVisible()
                ),
                Click.on(RegistroPage.BOTON_CONTINUAR)
        );

        actor.attemptsTo(
                DesplazarHasta.elElemento("inp_cupon"),
                Enter.theValue(envio.cupon()).into(RegistroPage.CAMPO_CUPON),
                OcultarTeclado.siEstaVisible(),
                Click.on(RegistroPage.BOTON_APLICAR),
                WaitUntil.the(RegistroPage.CUPON_APLICADO, isVisible()).forNoMoreThan(10).seconds(),
                DesplazarHasta.elElemento("opc_efectivo"),
                Click.on(RegistroPage.OPCION.of(envio.pago())),
                Click.on(RegistroPage.BOTON_CONTINUAR),
                WaitUntil.the(RegistroPage.ACEPTAR_DIALOGO, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistroPage.ACEPTAR_DIALOGO),
                WaitUntil.the(ConstanciaPage.CODIGO, isVisible()).forNoMoreThan(10).seconds()
        );

        actor.remember(CODIGO_ENVIO, Text.of(ConstanciaPage.CODIGO).answeredBy(actor));
    }
}
