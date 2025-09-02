package com.mycompany.ex003;

public class Palavra {

    String p1;

    public Palavra(String p1) {
        this.p1 = p1;
    }

    public String inverter() {
        return new StringBuilder(p1).reverse().toString();
    }

}
