package com.universidad.tienda.facade;

public class SMSService {
    public void enviar(String telefono, String mensaje) {
        System.out.println("SMS → " + telefono + ": " + mensaje);
    }
}

