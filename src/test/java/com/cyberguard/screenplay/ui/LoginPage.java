package com.cyberguard.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {

    public static final Target INPUT_EMAIL = Target.the("campo de correo")
            .located(By.xpath("//*[@data-testid='login-email' or @id='email' or @name='email' or @type='email' or @id='username' or @name='username' or contains(@placeholder,'usuario') or contains(@placeholder,'correo') or contains(@placeholder,'mail') or contains(@formcontrolname,'email') or contains(@formcontrolname,'username')]"));

    public static final Target INPUT_PASSWORD = Target.the("campo de contraseña")
            .located(By.xpath("//*[@data-testid='login-password' or @id='password' or @name='password' or @type='password' or contains(@placeholder,'contrase') or contains(@placeholder,'password') or contains(@formcontrolname,'password')]"));

    public static final Target BTN_INGRESAR = Target.the("botón ingresar")
            .located(By.xpath("//*[@data-testid='login-submit' or @id='login-button' or @type='submit' or @type='button' or contains(.,'Ingresar') or contains(.,'Iniciar sesi') or contains(.,'Login') or contains(.,'Sign in')][not(self::script)]"));

    private LoginPage() {
    }
}