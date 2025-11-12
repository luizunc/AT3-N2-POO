package com.jogo.projeto.controller;

import com.jogo.projeto.model.Jogo;
import com.jogo.projeto.model.Venda;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Classe VendaController - Demonstra os princípios GRASP de CONTROLLER e LOW COUPLING
 * 
 * PADRÃO GRASP APLICADO: CONTROLLER
 * JUSTIFICATIVA: Esta classe atua como um controlador que:
 * 1. Coordena as operações do sistema de vendas
 * 2. Delega responsabilidades para as classes apropriadas
 * 3. Controla o fluxo de operações sem implementar lógica de negócio complexa
 * 4. Serve como ponto de entrada para operações do sistema
 * 
 * PADRÃO GRASP APLICADO: LOW COUPLING (Baixo Acoplamento)
 * JUSTIFICATIVA: Esta classe minimiza dependências:
 * 1. Não conhece detalhes internos das outras classes
 * 2. Usa interfaces públicas das classes Jogo e Venda
 * 3. Pode ser facilmente modificada sem afetar outras classes
 * 4. As mudanças nas classes de domínio não afetam significativamente o controller
 */
public class VendaController {
    private Map<String, Jogo> catalogoJogos;
    private Map<String, Venda> vendasAbertas;
    private List<Venda> vendasFinalizadas;
    private int proximoNumeroVenda;
    
    /**
     * Construtor do Controller
     * LOW COUPLING: Inicializa suas próprias estruturas de dados sem depender de outras classes
     */
    public VendaController() {
        this.catalogoJogos = new HashMap<>();
        this.vendasAbertas = new HashMap<>();
        this.vendasFinalizadas = new ArrayList<>();
        this.proximoNumeroVenda = 1;
        inicializarCatalogo();
    }
    
    /**
     * CONTROLLER: Método que coordena a inicialização do catálogo
     * LOW COUPLING: Cria jogos usando apenas o construtor público da classe Jogo
     */
    private void inicializarCatalogo() {
        adicionarJogoAoCatalogo(new Jogo("The Witcher 3", "RPG", 
            new BigDecimal("89.90"), "PC", 10));
        adicionarJogoAoCatalogo(new Jogo("FIFA 24", "Esporte", 
            new BigDecimal("199.90"), "PlayStation", 5));
        adicionarJogoAoCatalogo(new Jogo("Minecraft", "Sandbox", 
            new BigDecimal("59.90"), "PC", 15));
        adicionarJogoAoCatalogo(new Jogo("Call of Duty", "FPS", 
            new BigDecimal("249.90"), "Xbox", 8));
    }
    
    /**
     * CONTROLLER: Coordena a adição de jogos ao catálogo
     * LOW COUPLING: Usa apenas métodos públicos da classe Jogo
     */
    public void adicionarJogoAoCatalogo(Jogo jogo) {
        catalogoJogos.put(jogo.getTitulo().toLowerCase(), jogo);
    }
    
    /**
     * CONTROLLER: Coordena a criação de uma nova venda
     * LOW COUPLING: Delega a criação da venda para a classe Venda
     */
    public String iniciarNovaVenda() {
        String numeroVenda = "V" + String.format("%04d", proximoNumeroVenda++);
        Venda novaVenda = new Venda(numeroVenda);
        vendasAbertas.put(numeroVenda, novaVenda);
        return numeroVenda;
    }
    
    /**
     * CONTROLLER: Coordena a adição de itens à venda
     * LOW COUPLING: Usa apenas interfaces públicas das classes Jogo e Venda
     */
    public boolean adicionarItemVenda(String numeroVenda, String tituloJogo, int quantidade) {
        Venda venda = vendasAbertas.get(numeroVenda);
        if (venda == null || !venda.podeSerModificada()) {
            return false;
        }
        
        Jogo jogo = buscarJogo(tituloJogo);
        if (jogo == null) {
            return false;
        }
        
        return venda.adicionarItem(jogo, quantidade);
    }
    
    /**
     * CONTROLLER: Coordena a finalização da venda
     * LOW COUPLING: Delega a lógica de finalização para a classe Venda
     */
    public boolean finalizarVenda(String numeroVenda) {
        Venda venda = vendasAbertas.get(numeroVenda);
        if (venda == null) {
            return false;
        }
        
        if (venda.finalizarVenda()) {
            vendasAbertas.remove(numeroVenda);
            vendasFinalizadas.add(venda);
            return true;
        }
        
        return false;
    }
    
    /**
     * LOW COUPLING: Método auxiliar que encapsula a busca de jogos
     */
    private Jogo buscarJogo(String titulo) {
        return catalogoJogos.get(titulo.toLowerCase());
    }
    
    /**
     * CONTROLLER: Coordena a consulta de jogos disponíveis
     * LOW COUPLING: Usa apenas métodos públicos da classe Jogo
     */
    public List<Jogo> listarJogosDisponiveis() {
        List<Jogo> jogosDisponiveis = new ArrayList<>();
        for (Jogo jogo : catalogoJogos.values()) {
            if (jogo.isDisponivel()) {
                jogosDisponiveis.add(jogo);
            }
        }
        return jogosDisponiveis;
    }
    
    /**
     * CONTROLLER: Coordena a consulta de vendas
     */
    public Venda consultarVenda(String numeroVenda) {
        // Primeiro verifica vendas abertas
        Venda venda = vendasAbertas.get(numeroVenda);
        if (venda != null) {
            return venda;
        }
        
        // Depois verifica vendas finalizadas
        for (Venda vendaFinalizada : vendasFinalizadas) {
            if (vendaFinalizada.getNumeroVenda().equals(numeroVenda)) {
                return vendaFinalizada;
            }
        }
        
        return null;
    }
    
    /**
     * CONTROLLER: Coordena a geração de relatórios
     * LOW COUPLING: Usa apenas interfaces públicas das outras classes
     */
    public String gerarRelatorioVendas() {
        StringBuilder relatorio = new StringBuilder();
        relatorio.append("=== RELATÓRIO DE VENDAS ===\n");
        relatorio.append(String.format("Vendas Abertas: %d\n", vendasAbertas.size()));
        relatorio.append(String.format("Vendas Finalizadas: %d\n", vendasFinalizadas.size()));
        
        BigDecimal totalVendas = BigDecimal.ZERO;
        for (Venda venda : vendasFinalizadas) {
            totalVendas = totalVendas.add(venda.getValorTotal());
        }
        
        relatorio.append(String.format("Valor Total Vendido: R$ %.2f\n", totalVendas));
        return relatorio.toString();
    }
    
    /**
     * LOW COUPLING: Método que retorna informações sem expor estruturas internas
     */
    public int getQuantidadeJogosCatalogo() {
        return catalogoJogos.size();
    }
}
