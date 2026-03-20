package com.cyberguard.screenplay.stepdefinitions;

import com.cyberguard.screenplay.questions.AmenazaApareceEnAlertas;
import com.cyberguard.screenplay.questions.ConfirmacionDeRegistroVisible;
import com.cyberguard.screenplay.questions.ErrorDeValidacionVisible;
import com.cyberguard.screenplay.config.TestData;
import com.cyberguard.screenplay.tasks.IniciarSesion;
import com.cyberguard.screenplay.tasks.RegistrarAmenazaSinSeveridad;
import com.cyberguard.screenplay.tasks.RegistrarAmenazaValida;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.GivenWhenThen;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static org.hamcrest.Matchers.is;

public class GestionAmenazasStepDefinitions {

    @Before
    public void configurarEscenario() {
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("Administrador");
    }

    @Given("que el administrador inicia sesión en CyberGuard")
    public void iniciarSesion() {
        OnStage.theActorInTheSpotlight().attemptsTo(IniciarSesion.conCredencialesAdmin());
    }

    @When("registra una amenaza con tipo {string}, severidad {string} e IP origen {string}")
    public void registrarAmenazaValida(String tipo, String severidad, String ipOrigen) {
        OnStage.theActorInTheSpotlight().remember("ipAmenazaEsperada", ipOrigen);
        OnStage.theActorInTheSpotlight().attemptsTo(RegistrarAmenazaValida.conDatos(tipo, severidad, ipOrigen));
    }

    @Then("el sistema confirma el registro de la amenaza")
    public void validarConfirmacion() {
        OnStage.theActorInTheSpotlight().should(GivenWhenThen.seeThat(ConfirmacionDeRegistroVisible.enPantalla()));
    }

    @And("la amenaza aparece en la vista de alertas")
    public void validarAmenazaEnAlertas() {
        String ipAmenazaEsperada = OnStage.theActorInTheSpotlight().recall("ipAmenazaEsperada");
        OnStage.theActorInTheSpotlight().should(
            GivenWhenThen.seeThat(AmenazaApareceEnAlertas.conIp(ipAmenazaEsperada), is(true))
        );
    }

    @When("intenta registrar una amenaza sin severidad")
    public void registrarAmenazaSinSeveridad() {
        OnStage.theActorInTheSpotlight().remember("ipAmenazaNoEsperada", TestData.AMENAZA_IP_INVALIDA);
        OnStage.theActorInTheSpotlight().attemptsTo(RegistrarAmenazaSinSeveridad.conDatosInvalidos());
    }

    @Then("el sistema muestra validación de campo obligatorio")
    public void validarErrorCampoObligatorio() {
        OnStage.theActorInTheSpotlight().should(GivenWhenThen.seeThat(ErrorDeValidacionVisible.enPantalla()));
    }

    @And("no se registra una nueva amenaza")
    public void validarNoRegistro() {
        String ipAmenazaNoEsperada = OnStage.theActorInTheSpotlight().recall("ipAmenazaNoEsperada");
        OnStage.theActorInTheSpotlight().should(
            GivenWhenThen.seeThat(AmenazaApareceEnAlertas.conIp(ipAmenazaNoEsperada), is(false))
        );
    }
}