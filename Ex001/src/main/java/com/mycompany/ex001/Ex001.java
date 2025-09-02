
package com.mycompany.ex001;

import java.util.Scanner;


public class Ex001 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite a palavra que deseja: ");       
        
        String p1 = scanner.nextLine();
        
        Letras l1 = new Letras(p1);
        
        System.out.println(l1.exibir());
        
        
    }
}
