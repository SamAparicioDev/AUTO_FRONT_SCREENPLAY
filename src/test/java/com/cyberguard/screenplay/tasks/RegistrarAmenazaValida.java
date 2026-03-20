package com.cyberguard.screenplay.tasks;

import com.cyberguard.screenplay.interactions.EscribirEnCampo;
import com.cyberguard.screenplay.interactions.HacerClick;
import com.cyberguard.screenplay.ui.ThreatPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarAmenazaValida implements Task {

    private final String tipo;
    private final String severidad;
    private final String ipOrigen;

    public RegistrarAmenazaValida(String tipo, String severidad, String ipOrigen) {
        this.tipo = tipo;
        this.severidad = severidad;
        this.ipOrigen = ipOrigen;
    }

    public static RegistrarAmenazaValida conDatos(String tipo, String severidad, String ipOrigen) {
        return Tasks.instrumented(RegistrarAmenazaValida.class, tipo, severidad, ipOrigen);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            WaitUntil.the(ThreatPage.INPUT_IP_ORIGEN, isVisible()).forNoMoreThan(15).seconds(),
                SelectFromOptions.byVisibleText(severidad).from(ThreatPage.SELECT_SEVERIDAD),
                EscribirEnCampo.elValor(ipOrigen, ThreatPage.INPUT_IP_ORIGEN),
                EscribirEnCampo.elValor("Amenaza de prueba registrada por automatización.", ThreatPage.INPUT_DESCRIPCION),
                HacerClick.en(ThreatPage.BTN_GUARDAR_AMENAZA)
        );
    }
}