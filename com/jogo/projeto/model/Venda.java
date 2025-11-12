package com.jogo.projeto.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe Venda - Demonstra os princípios GRASP de CREATOR e HIGH COHESION
 * 
 * PADRÃO GRASP APLICADO: CREATOR
 * JUSTIFICATIVA: Esta classe é responsável por criar instâncias de ItemVenda porque:
 * 1. Venda contém ou agrega ItemVenda
 * 2. Venda usa intimamente ItemVenda
 * 3. Venda tem os dados necessários para inicializar ItemVenda
 * 4. Venda registra ItemVenda
 * 
 * PADRÃO GRASP APLICADO: HIGH COHESION
 * JUSTIFICATIVA: Todas as responsabilidades da classe estão relacionadas ao
 * conceito de uma venda: adicionar itens, calcular total, finalizar venda, etc.
 */
public class Venda {
    private String numeroVenda;
    private LocalDateTime dataVenda;
    private List<ItemVenda> itens;
    private BigDecimal valorTotal;
    private String status;
    
    /**
     * Construtor da Venda
     * HIGH COHESION: Inicializa todos os atributos relacionados à venda
     */
    public Venda(String numeroVenda) {
        this.numeroVenda = numeroVenda;
        this.dataVenda = LocalDateTime.now();
        this.itens = new ArrayList<>();
        this.valorTotal = BigDecimal.ZERO;
        this.status = "ABERTA";
    }
    
    /**
     * Método que demonstra o padrão CREATOR
     * CREATOR: A classe Venda cria instâncias de ItemVenda porque ela contém
     * e gerencia uma coleção de itens de venda
     */
    public boolean adicionarItem(Jogo jogo, int quantidade) {
        // Verifica se o jogo está disponível
        if (!jogo.isDisponivel() || jogo.getQuantidadeEstoque() < quantidade) {
            return false;
        }
        
        // CREATOR: Venda cria o ItemVenda
        ItemVenda novoItem = new ItemVenda(jogo, quantidade);
        
        if (novoItem.isValido()) {
            itens.add(novoItem);
            recalcularTotal();
            return true;
        }
        
        return false;
    }
    
    /**
     * HIGH COHESION: Método relacionado diretamente com a responsabilidade da venda
     */
    private void recalcularTotal() {
        valorTotal = BigDecimal.ZERO;
        for (ItemVenda item : itens) {
            valorTotal = valorTotal.add(item.getSubtotal());
        }
    }
    
    /**
     * Finaliza a venda e atualiza o estoque dos jogos
     * HIGH COHESION: Operação diretamente relacionada ao ciclo de vida da venda
     */
    public boolean finalizarVenda() {
        if (itens.isEmpty()) {
            return false;
        }
        
        // Atualiza o estoque dos jogos
        for (ItemVenda item : itens) {
            if (!item.getJogo().reduzirEstoque(item.getQuantidade())) {
                return false; // Falha se não conseguir reduzir estoque
            }
        }
        
        status = "FINALIZADA";
        return true;
    }
    
    /**
     * HIGH COHESION: Método para obter informações da venda
     */
    public int getQuantidadeItens() {
        return itens.size();
    }
    
    /**
     * HIGH COHESION: Verifica se a venda pode ser modificada
     */
    public boolean podeSerModificada() {
        return "ABERTA".equals(status);
    }
    
    // Getters - HIGH COHESION: Acesso aos dados da venda
    public String getNumeroVenda() {
        return numeroVenda;
    }
    
    public LocalDateTime getDataVenda() {
        return dataVenda;
    }
    
    public List<ItemVenda> getItens() {
        return new ArrayList<>(itens); // Retorna cópia para manter encapsulamento
    }
    
    public BigDecimal getValorTotal() {
        return valorTotal;
    }
    
    public String getStatus() {
        return status;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("=== VENDA %s ===\n", numeroVenda));
        sb.append(String.format("Data: %s\n", dataVenda));
        sb.append(String.format("Status: %s\n", status));
        sb.append("Itens:\n");
        
        for (ItemVenda item : itens) {
            sb.append("  ").append(item.toString()).append("\n");
        }
        
        sb.append(String.format("TOTAL: R$ %.2f\n", valorTotal));
        return sb.toString();
    }
}
