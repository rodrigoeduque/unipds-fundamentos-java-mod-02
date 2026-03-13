package br.com.rodrigoeduque;

import java.math.BigDecimal;

public record ItemCardapio(
        Long id,
        String nome,
        String descricao,
        CategoriaCardapio categoria,
        BigDecimal preco,
        BigDecimal precoPromocional
) {

}
