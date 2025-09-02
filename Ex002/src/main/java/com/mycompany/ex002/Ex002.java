package com.mycompany.ex002;

import java.util.Scanner;

public class Ex002 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite a palavra que deseja: ");

        String p1 = scanner.nextLine();

        Caracter c1 = new Caracter(p1);

        c1.mudar();
        System.out.println(c1.exibir());
    }
}
