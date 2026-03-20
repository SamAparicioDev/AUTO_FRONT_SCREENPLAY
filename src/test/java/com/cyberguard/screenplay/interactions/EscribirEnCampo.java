package com.cyberguard.screenplay.interactions;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.targets.Target;

public class EscribirEnCampo {

    public static Performable elValor(String valor, Target campo) {
        return Task.where("Escribe un valor en un campo", Enter.theValue(valor).into(campo));
    }

    private EscribirEnCampo() {
    }
}