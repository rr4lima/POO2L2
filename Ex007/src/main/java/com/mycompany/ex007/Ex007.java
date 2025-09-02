package com.mycompany.ex007;

import java.util.Scanner;

public class Ex007 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite seu email:   ");

        String email = scanner.nextLine();
        Email email2 = new Email(email);
        System.out.println("Domínio: " + email2.extrair());

    }
}
