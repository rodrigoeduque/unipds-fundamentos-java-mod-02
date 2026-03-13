package br.com.rodrigoeduque;

import com.google.gson.Gson;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Database {

    public List<ItemCardapio> listaDeItensCardapio() {

        List<ItemCardapio> itens = new ArrayList<>();

        ItemCardapio refrescoDoChaves = new ItemCardapio(1L, "Refresco do Chaves", """
                Suco de Limão, que parece tamarindo, mas tem gosto de groselha""", CategoriaCardapio.BEBIDAS, new BigDecimal("2.99"), null);
        System.out.println(new Gson().toJson(refrescoDoChaves));

        itens.add(refrescoDoChaves);

        ItemCardapio sanduicheDePresunto = new ItemCardapio(2L, "Sanduíche de Presunto", """
                O preferido do Chaves, com pão francês fresquinho e fatias generosas de presunto""", CategoriaCardapio.PRATOS_PRINCIPAIS, new BigDecimal("5.50"), null);
        System.out.println(new Gson().toJson(sanduicheDePresunto));
        itens.add(sanduicheDePresunto);

        ItemCardapio churrosDaDonaFlorinda = new ItemCardapio(3L, "Churros da Dona Florinda", """
                Churros crocantes recheados com doce de leite, preparados no capricho""", CategoriaCardapio.SOBREMESAS, new BigDecimal("3.50"), null);
        System.out.println(new Gson().toJson(churrosDaDonaFlorinda));
        itens.add(churrosDaDonaFlorinda);

        ItemCardapio tortinhaDeMerengue = new ItemCardapio(4L, "Tortinha de Merengue", """
                Aquela que o Chaves saboreou no restaurante da Dona Florinda (se o Sr. Barriga permitir!)""", CategoriaCardapio.SOBREMESAS, new BigDecimal("4.00"), null);
        System.out.println(new Gson().toJson(tortinhaDeMerengue));
        itens.add(tortinhaDeMerengue);

        ItemCardapio cafeDaDonaFlorinda = new ItemCardapio(5L, "Cafezinho da Dona Florinda", """
                "Não gostaria de entrar para tomar uma xícara de café?" - Servido com toda a elegância""", CategoriaCardapio.BEBIDAS, new BigDecimal("1.50"), null);
        System.out.println(new Gson().toJson(cafeDaDonaFlorinda));
        itens.add(cafeDaDonaFlorinda);

        return itens;
    }
}
