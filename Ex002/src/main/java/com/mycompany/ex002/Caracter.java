package com.mycompany.ex002;

public class Caracter {

    String p1;

    public Caracter(String p1) {
        this.p1 = p1;
    }

    public String mudar() {
       p1 = p1.replace('a', '*');
       return p1;
    }
    
    public String exibir (){
        return "Texto  modificado: " + p1;
    }
}
