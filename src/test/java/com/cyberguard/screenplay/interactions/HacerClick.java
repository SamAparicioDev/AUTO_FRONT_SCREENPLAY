package com.cyberguard.screenplay.interactions;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;

public class HacerClick {

    public static Performable en(Target objetivo) {
        return Task.where("Hace click en un objetivo", Click.on(objetivo));
    }

    private HacerClick() {
    }
}