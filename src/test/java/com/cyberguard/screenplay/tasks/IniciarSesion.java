package com.cyberguard.screenplay.tasks;

import com.cyberguard.screenplay.config.TestData;
import com.cyberguard.screenplay.interactions.EscribirEnCampo;
import com.cyberguard.screenplay.interactions.HacerClick;
import com.cyberguard.screenplay.ui.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class IniciarSesion implements Task {

    private final String correo;
    private final String contrasena;

    public IniciarSesion(String correo, String contrasena) {
        this.correo = correo;
        this.contrasena = contrasena;
    }

    public static IniciarSesion conCredencialesAdmin() {
        return Tasks.instrumented(IniciarSesion.class, TestData.ADMIN_USERNAME, TestData.ADMIN_PASSWORD);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.url(TestData.BASE_URL + "/"),
                WaitUntil.the(LoginPage.INPUT_EMAIL, isVisible()).forNoMoreThan(15).seconds(),
                EscribirEnCampo.elValor(correo, LoginPage.INPUT_EMAIL),
                EscribirEnCampo.elValor(contrasena, LoginPage.INPUT_PASSWORD),
                HacerClick.en(LoginPage.BTN_INGRESAR)
        );
    }
}