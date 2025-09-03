

package com.mycompany.ex010;

import java.util.Scanner;


public class Ex010 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite uma palavra: ");
        
        String palavra = scanner.nextLine();
        Contar palavra2 = new Contar(palavra);
        
        System.out.println(palavra2.exibir());
    }
}
