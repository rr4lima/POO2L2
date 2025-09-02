package com.mycompany.ex004;

public class Palindromo {

    String palavra;

    public Palindromo(String palavra) {
        this.palavra = palavra;
    }

    public boolean ehPal() {
        String reset = palavra.replaceAll("\\s+", "").toLowerCase();
        String invertido = new StringBuilder(reset).reverse().toString();
        return reset.equals(invertido);
    }

    public String exibir() {
        if (ehPal()) {
            return "A palavra '" + palavra + "' é um palíndromo.";
        } else {
            return "A palavra '" + palavra + "' não é um palíndromo.";
        }

    }
}
