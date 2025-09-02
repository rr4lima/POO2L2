

package com.mycompany.ex004;

import java.util.Scanner;


public class Ex004 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite a palavra que deseja inverter: ");

        String p1 = scanner.nextLine();

        Palindromo c1 = new Palindromo(p1);
      
        System.out.println(c1.exibir());
       
    }
}
