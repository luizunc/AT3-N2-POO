package com.jogo.projeto.model;

import java.math.BigDecimal;

/**
 * Classe ItemVenda - Representa um item individual em uma venda
 * 
 * Esta classe será criada pela classe Venda, demonstrando o padrão CREATOR
 * LOW COUPLING: Possui baixo acoplamento, dependendo apenas da classe Jogo
 * HIGH COHESION: Todas as responsabilidades estão relacionadas a um item de venda
 */
public class ItemVenda {
    private Jogo jogo;
    private int quantidade;
    private BigDecimal precoUnitario;
    private BigDecimal subtotal;
    
    /**
     * Construtor do ItemVenda
     * Este objeto é criado pela classe Venda (padrão CREATOR)
     */
    public ItemVenda(Jogo jogo, int quantidade) {
        this.jogo = jogo;
        this.quantidade = quantidade;
        this.precoUnitario = jogo.getPreco();
        this.subtotal = jogo.calcularPrecoComDesconto(quantidade);
    }
    
    /**
     * HIGH COHESION: Método relacionado diretamente com o item de venda
     */
    public boolean isValido() {
        return jogo != null && quantidade > 0 && jogo.getQuantidadeEstoque() >= quantidade;
    }
    
    // Getters - HIGH COHESION: Acesso aos dados do item de venda
    public Jogo getJogo() {
        return jogo;
    }
    
    public int getQuantidade() {
        return quantidade;
    }
    
    public BigDecimal getPrecoUnitario() {
        return precoUnitario;
    }
    
    public BigDecimal getSubtotal() {
        return subtotal;
    }
    
    @Override
    public String toString() {
        return String.format("Item: %s | Qtd: %d | Preço Unit.: R$ %.2f | Subtotal: R$ %.2f",
                jogo.getTitulo(), quantidade, precoUnitario, subtotal);
    }
}
