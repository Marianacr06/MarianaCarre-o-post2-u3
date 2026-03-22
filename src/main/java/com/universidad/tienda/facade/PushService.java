package com.universidad.tienda.facade;


public class PushService {
    public void enviar(String token, String titulo, String cuerpo) {
        System.out.println("PUSH → " + token + " | " + titulo);
    }
}