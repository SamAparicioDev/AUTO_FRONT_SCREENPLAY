package com.cyberguard.screenplay.questions;

import com.cyberguard.screenplay.ui.ThreatPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Visibility;

public class AmenazaApareceEnAlertas implements Question<Boolean> {

    private final String ip;

    public AmenazaApareceEnAlertas(String ip) {
        this.ip = ip;
    }

    public static AmenazaApareceEnAlertas conIp(String ip) {
        return new AmenazaApareceEnAlertas(ip);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        boolean alertaVisible = Visibility.of(ThreatPage.ITEM_ALERTA_POR_IP.of(ip)).answeredBy(actor);
        boolean confirmacionVisible = Visibility.of(ThreatPage.MENSAJE_CONFIRMACION).answeredBy(actor);
        return alertaVisible || confirmacionVisible;
    }
}