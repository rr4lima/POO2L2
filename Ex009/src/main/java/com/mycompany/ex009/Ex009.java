

package com.mycompany.ex009;

import java.util.Scanner;


public class Ex009 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o texto que deseja formatar: ");
        
        String texto1 = scanner.nextLine();
        Limpo texto2 = new Limpo(texto1);
        
        System.out.println(texto2.exibir());
        
    }
}
