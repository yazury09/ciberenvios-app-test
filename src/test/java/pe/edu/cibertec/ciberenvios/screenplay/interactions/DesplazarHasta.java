package pe.edu.cibertec.ciberenvios.screenplay.interactions;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.webdriver.WebDriverFacade;
import org.openqa.selenium.WebDriver;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class DesplazarHasta implements Interaction {
    private final String id;

    public DesplazarHasta(String id) {
        this.id = id;
    }

    public static DesplazarHasta elElemento(String id) {
        return instrumented(DesplazarHasta.class, id);
    }

    @Override
    @Step("{0} se desplaza hasta #id")
    public <T extends Actor> void performAs(T actor) {
        WebDriverFacade facade = (WebDriverFacade) BrowseTheWeb.as(actor).getDriver();
        WebDriver driver = facade.getProxiedDriver();

        if (driver.findElements(AppiumBy.id(id)).isEmpty()) {
            driver.findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true))"
                            + ".scrollIntoView(new UiSelector().resourceId(\"edu.pe.cibertec.ciberenvios:id/" + id + "\"))"));
        }
    }
}
