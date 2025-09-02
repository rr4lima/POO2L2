package com.mycompany.ex001;

public class Letras {

    String texto;

    public Letras(String texto) {
        this.texto = texto;
    }

    public int contar() {
        return texto.length();
    }

    public String exibir() {
        return "A quantidade de letras é de: " + contar();
    }
}
