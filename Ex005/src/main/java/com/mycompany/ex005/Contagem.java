
package com.mycompany.ex005;

public class Contagem {
    String frase;
    
    public Contagem (String frase){
        this.frase = frase;
    }
    
    public int contar (){
      String[] palavras = frase.trim().split("\\s+");
      return palavras.length;
    }
    
    public String exibir () {
        return "A frase tem: " + contar() + " palavras.";
    } 
    
}
