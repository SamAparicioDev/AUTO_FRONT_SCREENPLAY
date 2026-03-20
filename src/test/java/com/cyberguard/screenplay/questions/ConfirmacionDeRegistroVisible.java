package com.cyberguard.screenplay.questions;

import com.cyberguard.screenplay.ui.ThreatPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Visibility;

public class ConfirmacionDeRegistroVisible implements Question<Boolean> {

    public static ConfirmacionDeRegistroVisible enPantalla() {
        return new ConfirmacionDeRegistroVisible();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        return Visibility.of(ThreatPage.MENSAJE_CONFIRMACION).answeredBy(actor);
    }
}