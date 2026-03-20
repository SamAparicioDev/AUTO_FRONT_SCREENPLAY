package com.cyberguard.screenplay.questions;

import com.cyberguard.screenplay.ui.ThreatPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Visibility;

public class ErrorDeValidacionVisible implements Question<Boolean> {

    public static ErrorDeValidacionVisible enPantalla() {
        return new ErrorDeValidacionVisible();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        boolean mensajeVisible = Visibility.of(ThreatPage.MENSAJE_ERROR_VALIDACION).answeredBy(actor);
        boolean botonDeshabilitado = ThreatPage.BTN_GUARDAR_AMENAZA.resolveFor(actor).isDisabled();
        return mensajeVisible || botonDeshabilitado;
    }
}