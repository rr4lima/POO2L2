package com.mycompany.ex003;

import java.util.Scanner;

public class Ex003 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite a palavra que deseja inverter: ");

        String p1 = scanner.nextLine();

        Palavra c1 = new Palavra(p1);
        
        System.out.println(c1.inverter());
    }
}
