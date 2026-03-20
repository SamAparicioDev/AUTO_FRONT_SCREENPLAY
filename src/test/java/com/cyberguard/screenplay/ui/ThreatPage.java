package com.cyberguard.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ThreatPage {

    public static final Target BTN_NUEVA_AMENAZA = Target.the("botón nueva amenaza")
            .located(By.xpath("//*[@data-testid='new-threat' or @id='new-threat' or contains(.,'Nueva amenaza')][not(self::script)]"));

    public static final Target INPUT_TIPO = Target.the("campo tipo de amenaza")
            .located(By.xpath("//*[@data-testid='threat-type' or @id='type' or @name='type']"));

    public static final Target SELECT_SEVERIDAD = Target.the("selector de severidad")
            .located(By.xpath("//*[@data-testid='threat-severity' or @id='severity' or @name='severity']"));

    public static final Target INPUT_IP_ORIGEN = Target.the("campo ip origen")
            .located(By.xpath("//*[@data-testid='threat-source-ip' or @id='sourceIp' or @name='sourceIp' or @name='ip']"));

    public static final Target INPUT_DESCRIPCION = Target.the("campo descripción")
            .located(By.xpath("//*[@data-testid='threat-description' or @id='description' or @name='description']"));

    public static final Target BTN_GUARDAR_AMENAZA = Target.the("botón guardar amenaza")
            .located(By.xpath("//*[@data-testid='save-threat' or @id='save-threat' or @type='submit' or contains(.,'Guardar') or contains(.,'Registrar')][not(self::script)]"));

    public static final Target MENSAJE_CONFIRMACION = Target.the("mensaje de confirmación")
            .located(By.xpath("//*[contains(@class,'success') or contains(.,'amenaza registrada') or contains(.,'registro exitoso')][not(self::script)]"));

    public static final Target MENSAJE_ERROR_VALIDACION = Target.the("mensaje de validación")
            .located(By.xpath("//*[contains(@class,'error') or contains(.,'obligatorio') or contains(.,'requerido')][not(self::script)]"));

    public static final Target ITEM_ALERTA_POR_IP = Target.the("amenaza visible en alertas")
            .locatedBy("//*[contains(@class,'alert') and contains(.,'{0}')][not(self::script)]");

    private ThreatPage() {
    }
}