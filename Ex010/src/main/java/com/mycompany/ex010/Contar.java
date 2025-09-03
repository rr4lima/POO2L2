
package com.mycompany.ex010;


public class Contar {
     String palavra;
     
     public Contar (String palavra){
         this.palavra = palavra;
     }
     
     public int contar(){
         return palavra.length();
     }
     
     public String exibir (){
         return "Quantidade de caracteres: " + contar();
     }
}
