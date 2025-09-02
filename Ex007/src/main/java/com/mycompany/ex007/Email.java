package com.mycompany.ex007;

public class Email {

    String email;

    public Email(String email) {
        this.email = email;
    }

    public String extrair() {
        int dps = email.indexOf("@");
        if (dps != -1 && dps < email.length() - 1) {
            return email.substring(dps + 1);
        } else {
            return "Email inválido";
        }

    }

}