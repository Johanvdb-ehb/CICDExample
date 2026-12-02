package be.ehb.cicd;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {

	static final String MESSAGE = "Hello, GitHub Actions!";

	/**
	 * Bouwt de HTML-pagina op. Deze methode schrijft niets naar schijf,
	 * zodat je ze eenvoudig kan testen.
	 */
	public static String generateHtml(String message) {
		return """
                <!DOCTYPE html>
                <html lang="nl">
                <head>
                    <meta charset="UTF-8">
                    <title>CI/CD met GitHub Actions</title>
                </head>
                <body>
                    <h1>%s</h1>
                </body>
                </html>
                """.formatted(message);
	}

	/**
	 * Schrijft de pagina naar target/site/index.html.
	 * GitHub Actions publiceert die map daarna op GitHub Pages.
	 */
	public static void main(String[] args) throws IOException {
		Path output = Path.of("target", "site", "index.html");
		Files.createDirectories(output.getParent());
		Files.writeString(output, generateHtml(MESSAGE));
		System.out.println("Website gegenereerd: " + output.toAbsolutePath());
		//
	}
}
