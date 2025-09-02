package com.mycompany.ex006;

public class Nome {

    String nome;

    public Nome(String nome) {
        this.nome = nome;
    }

    public String maiuscula() {
        String[] palavras = nome.split(" ");
        String resultado = "";
        for (String palavra : palavras) {
            if (!palavra.isEmpty()) {
                resultado += palavra.substring(0, 1).toUpperCase() + palavra.substring(1).toLowerCase() + " ";
            }
        }
        return resultado.trim();
    }

    public String exibir() {
        return "Frase formatada: " + maiuscula();
    }
}
