

package com.mycompany.ex005;

import java.util.Scanner;


public class Ex005 {

    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
        System.out.println("Digite a palavra que deseja contar: ");

        String p1 = scanner.nextLine();

        Contagem c1 = new Contagem(p1);
        c1.contar();
        System.out.println(c1.exibir());
    }
}
