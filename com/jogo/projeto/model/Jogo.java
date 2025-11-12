package com.jogo.projeto.model;

import java.math.BigDecimal;

/**
 * Classe Jogo - Demonstra o princípio GRASP de HIGH COHESION
 * 
 * PADRÃO GRASP APLICADO: HIGH COHESION (Alta Coesão)
 * JUSTIFICATIVA: Esta classe possui alta coesão pois todas as suas responsabilidades
 * estão relacionadas diretamente com o conceito de um jogo. Todos os métodos e
 * atributos trabalham juntos para representar e manipular as informações de um jogo.
 * A classe tem uma única responsabilidade bem definida: representar um jogo.
 */
public class Jogo {
    private String titulo;
    private String genero;
    private BigDecimal preco;
    private String plataforma;
    private int quantidadeEstoque;
    
    /**
     * Construtor da classe Jogo
     * Aplica o princípio de HIGH COHESION ao inicializar todos os atributos
     * relacionados ao conceito de jogo em um único local
     */
    public Jogo(String titulo, String genero, BigDecimal preco, String plataforma, int quantidadeEstoque) {
        this.titulo = titulo;
        this.genero = genero;
        this.preco = preco;
        this.plataforma = plataforma;
        this.quantidadeEstoque = quantidadeEstoque;
    }
    
    /**
     * Método que verifica disponibilidade do jogo
     * HIGH COHESION: Este método está diretamente relacionado com a responsabilidade
     * da classe Jogo, que é gerenciar informações sobre jogos
     */
    public boolean isDisponivel() {
        return quantidadeEstoque > 0;
    }
    
    /**
     * Método para reduzir estoque após venda
     * HIGH COHESION: Operação diretamente relacionada ao jogo
     */
    public boolean reduzirEstoque(int quantidade) {
        if (quantidadeEstoque >= quantidade) {
            quantidadeEstoque -= quantidade;
            return true;
        }
        return false;
    }
    
    /**
     * Método para calcular desconto baseado na quantidade
     * HIGH COHESION: Lógica de negócio relacionada ao preço do jogo
     */
    public BigDecimal calcularPrecoComDesconto(int quantidade) {
        BigDecimal precoTotal = preco.multiply(BigDecimal.valueOf(quantidade));
        
        // Desconto de 10% para compras acima de 3 jogos
        if (quantidade >= 3) {
            BigDecimal desconto = precoTotal.multiply(BigDecimal.valueOf(0.10));
            precoTotal = precoTotal.subtract(desconto);
        }
        
        return precoTotal;
    }
    
    // Getters - HIGH COHESION: Métodos de acesso aos atributos do jogo
    public String getTitulo() {
        return titulo;
    }
    
    public String getGenero() {
        return genero;
    }
    
    public BigDecimal getPreco() {
        return preco;
    }
    
    public String getPlataforma() {
        return plataforma;
    }
    
    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }
    
    @Override
    public String toString() {
        return String.format("Jogo: %s | Gênero: %s | Plataforma: %s | Preço: R$ %.2f | Estoque: %d",
                titulo, genero, plataforma, preco, quantidadeEstoque);
    }
}
