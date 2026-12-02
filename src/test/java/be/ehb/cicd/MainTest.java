package be.ehb.cicd;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    @Test
    void htmlIsAValidPage() {
        String html = Main.generateHtml("Test");

        assertTrue(html.startsWith("<!DOCTYPE html>"),
                "Moet beginnen met <!DOCTYPE html>");
        assertTrue(html.contains("</html>"),
                "Moet eindigen met </html>");
    }

    @Test
    void messageIsShownAsMainHeading() {
        String html = Main.generateHtml("Hallo studenten");

        assertTrue(html.contains("<h1>Hallo studenten</h1>"),
                "De boodschap moet in een h1 staan");
    }
}
