package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.DataTableType;
import io.cucumber.java.Transpose;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.DesplazarHasta;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Constancia;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Detalle;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AbrirCiberEnvios;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.Envio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IniciarSesion;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RegistrarEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.VolverAlInicio;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import java.util.Map;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class EnviosStepDefinitions {
    @DataTableType
    public Envio envio(Map<String, String> fila) {
        return new Envio(
                fila.get("destino"),
                fila.get("peso"),
                fila.get("servicio"),
                fila.get("destinatario"),
                fila.get("dni"),
                fila.get("celular"),
                fila.get("entrega"),
                fila.get("direccion"),
                fila.get("cupon"),
                fila.get("pago")
        );
    }

    @Given("que {actor} ingresó a CiberEnvíos")
    public void ingresoACiberEnvios(Actor actor) {
        actor.attemptsTo(
                AbrirCiberEnvios.enElLogin(),
                IniciarSesion.con("ana", "Cibertec123"),
                WaitUntil.the(InicioPage.SALUDO, isVisible()).forNoMoreThan(10).seconds()
        );
    }

    @When("registra un envío con los siguientes datos")
    public void registraUnEnvio(@Transpose Envio envio) {
        theActorInTheSpotlight().attemptsTo(RegistrarEnvio.con(envio));
    }

    @Then("debería recibir una constancia por {string}")
    public void deberiaRecibirUnaConstanciaPor(String monto) {
        theActorInTheSpotlight().attemptsTo(
                DesplazarHasta.elElemento("lbl_monto"),
                Ensure.that(Constancia.monto()).isEqualTo(monto)
        );
    }

    @When("rastrea el envío con el código recibido")
    public void rastreaElEnvioConElCodigoRecibido() {
        Actor actor = theActorInTheSpotlight();
        String codigo = actor.recall(RegistrarEnvio.CODIGO_ENVIO);

        actor.attemptsTo(
                VolverAlInicio.desdeLaConstancia(),
                RastrearEnvio.conCodigo(codigo)
        );
    }

    @Then("el envío debería estar {string}")
    public void elEnvioDeberiaEstar(String estado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Detalle.estado()).isEqualTo(estado)
        );
    }

    @Then("el detalle debería mostrar el código de la constancia")
    public void elDetalleDeberiaMostrarElCodigo() {
        Actor actor = theActorInTheSpotlight();
        String codigo = actor.recall(RegistrarEnvio.CODIGO_ENVIO);

        actor.attemptsTo(
                Ensure.that(Detalle.codigo()).isEqualTo(codigo)
        );
    }

    @Then("debería ver el mapa de la ruta")
    public void deberiaVerElMapaDeLaRuta() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(DetallePage.MAPA).isDisplayed()
        );
    }
}
