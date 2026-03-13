package br.com.rodrigoeduque;

import com.google.gson.Gson;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        Database database = new Database();
        database.listaDeItensCardapio().forEach(item -> {
            System.out.println("Item: " + item.nome() + " - " + item.categoria());
        });

    }
}