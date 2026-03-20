package com.cyberguard.screenplay.tasks;

import com.cyberguard.screenplay.interactions.EscribirEnCampo;
import com.cyberguard.screenplay.interactions.HacerClick;
import com.cyberguard.screenplay.ui.ThreatPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarAmenazaSinSeveridad implements Task {

    public static RegistrarAmenazaSinSeveridad conDatosInvalidos() {
        return Tasks.instrumented(RegistrarAmenazaSinSeveridad.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(ThreatPage.INPUT_IP_ORIGEN, isVisible()).forNoMoreThan(15).seconds(),
                HacerClick.en(ThreatPage.BTN_GUARDAR_AMENAZA)
        );
    }
}