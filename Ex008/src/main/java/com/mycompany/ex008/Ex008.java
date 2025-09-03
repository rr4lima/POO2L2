

package com.mycompany.ex008;

import java.util.Scanner;


public class Ex008 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite sua senha: ");
        
        String senha = scanner.nextLine();
        Senha senha2 = new Senha(senha);
        
        System.out.println(senha2.exibir());
    }
}
