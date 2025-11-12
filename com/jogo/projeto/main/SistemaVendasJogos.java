package com.jogo.projeto.main;

import com.jogo.projeto.controller.VendaController;
import com.jogo.projeto.model.Jogo;
import com.jogo.projeto.model.Venda;

import java.util.List;
import java.util.Scanner;

/**
 * Classe Principal - Demonstra o funcionamento do Sistema de Vendas de Jogos
 * 
 * Esta classe demonstra a aplicação prática dos princípios GRASP implementados:
 * - HIGH COHESION na classe Jogo
 * - CREATOR na classe Venda (criando ItemVenda)
 * - CONTROLLER na classe VendaController
 * - LOW COUPLING entre todas as classes
 */
public class SistemaVendasJogos {
    
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE VENDAS DE JOGOS ===");
        System.out.println("Demonstração dos Princípios GRASP\n");
        
        // CONTROLLER: Usando o controller para coordenar as operações
        VendaController controller = new VendaController();
        
        demonstrarSistema(controller);
    }
    
    /**
     * Método que demonstra o funcionamento completo do sistema
     */
    private static void demonstrarSistema(VendaController controller) {
        System.out.println("1. LISTANDO JOGOS DISPONÍVEIS (HIGH COHESION - Classe Jogo):");
        System.out.println("   Cada jogo gerencia suas próprias informações de forma coesa\n");
        
        List<Jogo> jogosDisponiveis = controller.listarJogosDisponiveis();
        for (Jogo jogo : jogosDisponiveis) {
            System.out.println("   " + jogo);
        }
        
        System.out.println("\n" + "=".repeat(60));
        
        System.out.println("\n2. INICIANDO NOVA VENDA (CONTROLLER):");
        System.out.println("   O Controller coordena a criação da venda\n");
        
        // CONTROLLER: Coordenando a criação de uma nova venda
        String numeroVenda = controller.iniciarNovaVenda();
        System.out.println("   Venda criada: " + numeroVenda);
        
        System.out.println("\n" + "=".repeat(60));
        
        System.out.println("\n3. ADICIONANDO ITENS À VENDA (CREATOR + LOW COUPLING):");
        System.out.println("   A classe Venda cria ItemVenda (CREATOR)");
        System.out.println("   Classes interagem através de interfaces públicas (LOW COUPLING)\n");
        
        // Adicionando itens à venda
        boolean item1 = controller.adicionarItemVenda(numeroVenda, "The Witcher 3", 2);
        boolean item2 = controller.adicionarItemVenda(numeroVenda, "Minecraft", 1);
        boolean item3 = controller.adicionarItemVenda(numeroVenda, "FIFA 24", 3);
        
        System.out.println("   Item 1 (The Witcher 3 x2): " + (item1 ? "Adicionado" : "Falha"));
        System.out.println("   Item 2 (Minecraft x1): " + (item2 ? "Adicionado" : "Falha"));
        System.out.println("   Item 3 (FIFA 24 x3): " + (item3 ? "Adicionado" : "Falha"));
        
        System.out.println("\n" + "=".repeat(60));
        
        System.out.println("\n4. CONSULTANDO VENDA (CONTROLLER + HIGH COHESION):");
        System.out.println("   Controller coordena a consulta");
        System.out.println("   Venda exibe suas informações de forma coesa\n");
        
        Venda vendaConsultada = controller.consultarVenda(numeroVenda);
        if (vendaConsultada != null) {
            System.out.println(vendaConsultada);
        }
        
        System.out.println("=".repeat(60));
        
        System.out.println("\n5. FINALIZANDO VENDA (CONTROLLER + HIGH COHESION):");
        System.out.println("   Controller coordena a finalização");
        System.out.println("   Venda gerencia sua própria finalização e atualização de estoque\n");
        
        boolean vendaFinalizada = controller.finalizarVenda(numeroVenda);
        System.out.println("   Venda finalizada: " + (vendaFinalizada ? "Sucesso" : "Falha"));
        
        if (vendaFinalizada) {
            Venda vendaFinal = controller.consultarVenda(numeroVenda);
            System.out.println("\n   Status final da venda:");
            System.out.println(vendaFinal);
        }
        
        System.out.println("=".repeat(60));
        
        System.out.println("\n6. VERIFICANDO ESTOQUE ATUALIZADO (HIGH COHESION):");
        System.out.println("   Cada jogo gerencia seu próprio estoque\n");
        
        List<Jogo> jogosAtualizados = controller.listarJogosDisponiveis();
        for (Jogo jogo : jogosAtualizados) {
            System.out.println("   " + jogo);
        }
        
        System.out.println("\n" + "=".repeat(60));
        
        System.out.println("\n7. RELATÓRIO DE VENDAS (CONTROLLER + LOW COUPLING):");
        System.out.println("   Controller gera relatório usando interfaces públicas\n");
        
        System.out.println(controller.gerarRelatorioVendas());
        
        System.out.println("=".repeat(60));
        
        System.out.println("\n=== RESUMO DOS PADRÕES GRASP IMPLEMENTADOS ===");
        System.out.println();
        System.out.println("✓ HIGH COHESION (Alta Coesão):");
        System.out.println("  - Classe Jogo: Todas as responsabilidades relacionadas a jogos");
        System.out.println("  - Classe Venda: Todas as responsabilidades relacionadas a vendas");
        System.out.println("  - Classe ItemVenda: Responsabilidades de um item de venda");
        System.out.println();
        System.out.println("✓ CREATOR (Criador):");
        System.out.println("  - Classe Venda cria instâncias de ItemVenda");
        System.out.println("  - Justificativa: Venda contém, usa e tem dados para ItemVenda");
        System.out.println();
        System.out.println("✓ CONTROLLER (Controlador):");
        System.out.println("  - Classe VendaController coordena operações do sistema");
        System.out.println("  - Delega responsabilidades sem implementar lógica complexa");
        System.out.println();
        System.out.println("✓ LOW COUPLING (Baixo Acoplamento):");
        System.out.println("  - Classes interagem através de interfaces públicas");
        System.out.println("  - Mudanças em uma classe não afetam significativamente outras");
        System.out.println("  - Controller não conhece detalhes internos das outras classes");
        System.out.println();
        System.out.println("=== DEMONSTRAÇÃO CONCLUÍDA ===");
    }
}
