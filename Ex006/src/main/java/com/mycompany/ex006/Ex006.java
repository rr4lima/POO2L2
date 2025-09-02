

package com.mycompany.ex006;

import java.util.Scanner;

public class Ex006 {

    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);

        System.out.print("Digite seu nome completo: ");
        String nome = scanner.nextLine();

        Nome pessoa = new Nome(nome);
        System.out.println(pessoa.exibir());
    }
}
