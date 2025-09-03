
package com.mycompany.ex009;


public class Limpo {
    String texto;
    
    public Limpo (String texto){
        this.texto = texto;
    }
    
    public String limpar (){
        return texto.replaceAll(" ", "");
    }
    
    public String exibir (){
        return "Frase formatada: " + limpar();
    }
}
