package com.demoblaze;

import com.intuit.karate.junit5.Karate;
import org.junit.jupiter.api.AfterAll;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

public class DemoblazeTest {

    @Karate.Test
    Karate testAll() {
        return Karate.run("classpath:com/demoblaze/signup_login.feature");
    }

    @AfterAll
    static void openReport() {
        try {
            File reportFile = new File("target/karate-reports/karate-summary.html");
            if (reportFile.exists()) {
                Desktop.getDesktop().browse(reportFile.toURI());
            } else {
                System.out.println("⚠️ No se encontró el reporte: " + reportFile.getAbsolutePath());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}