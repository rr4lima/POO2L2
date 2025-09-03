package com.mycompany.ex008;

public class Senha {

    String senha;

    public Senha(String senha) {
        this.senha = senha;
    }

    public String ocultar() {
        int tam = senha.length();

        if (tam <= 2) {
            return senha;
        }
        String oculto = "*".repeat(tam - 2);
        String visivel = senha.substring(tam - 2);
        return oculto + visivel;
    }
    
    public String exibir (){
        return "Senha oculta: " + ocultar();
    }
}
