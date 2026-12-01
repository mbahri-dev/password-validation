package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Passwort eingeben: ");
            String password = scanner.nextLine();

            ValidationResult result = PasswordValidator.validate(password);

            if (result.isValid()) {
                System.out.println("Das Passwort erfüllt alle Kriterien");
                break;
            } else {
                System.out.println("Das Passwort erfüllt nicht alle Kriterien!");

                for (String reason : result.getReasons()) {
                    System.out.println("- " + reason);
                }

                String generatedPassword = PasswordValidator.generateSecurePassword(
                        12, "!@#$%^&*?_-+"
                );

                System.out.println("\nPasswortvorschlag: " + generatedPassword);
                System.out.println("\nVersuche es erneut.");
            }
        }

        scanner.close();
    }
}