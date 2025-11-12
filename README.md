# Sistema de Vendas de Jogos - Princípios GRASP

Este projeto demonstra a aplicação prática dos princípios GRASP (General Responsibility Assignment Software Patterns) em um sistema simples de vendas de jogos desenvolvido em Java.

## Princípios GRASP Implementados

### 1. **HIGH COHESION (Alta Coesão)**
- **Classe:** `Jogo`
- **Implementação:** Todas as responsabilidades da classe estão relacionadas ao conceito de um jogo
- **Métodos coesos:** `isDisponivel()`, `reduzirEstoque()`, `calcularPrecoComDesconto()`
- **Justificativa:** A classe tem uma única responsabilidade bem definida: representar e gerenciar informações de um jogo

### 2. **CREATOR (Criador)**
- **Classes:** `Venda` cria `ItemVenda`
- **Implementação:** A classe `Venda` é responsável por criar instâncias de `ItemVenda`
- **Justificativa:** 
  - Venda contém ou agrega ItemVenda
  - Venda usa intimamente ItemVenda
  - Venda tem os dados necessários para inicializar ItemVenda
  - Venda registra ItemVenda

### 3. **CONTROLLER (Controlador)**
- **Classe:** `VendaController`
- **Implementação:** Coordena as operações do sistema sem implementar lógica de negócio complexa
- **Responsabilidades:**
  - Coordenar operações do sistema
  - Delegar responsabilidades para classes apropriadas
  - Servir como ponto de entrada para operações
- **Justificativa:** Centraliza o controle do fluxo de operações mantendo baixo acoplamento

### 4. **LOW COUPLING (Baixo Acoplamento)**
- **Implementação:** Todas as classes interagem através de interfaces públicas
- **Características:**
  - Classes não conhecem detalhes internos umas das outras
  - Mudanças em uma classe não afetam significativamente outras
  - Uso de encapsulamento e métodos públicos bem definidos
- **Justificativa:** Facilita manutenção e evolução do sistema

## Estrutura do Projeto

**Package Base:** `com.jogo.projeto`

A estrutura foi organizada seguindo os princípios GRASP, separando as classes por responsabilidades:

```
├── com/
│   └── jogo/
│       └── projeto/
│           ├── model/                     # Classes de domínio (HIGH COHESION)
│           │   ├── Jogo.java             # Entidade Jogo (HIGH COHESION)
│           │   ├── ItemVenda.java        # Entidade ItemVenda 
│           │   └── Venda.java            # Entidade Venda (CREATOR)
│           ├── controller/               # Classes de controle (CONTROLLER)
│           │   └── VendaController.java  # Controlador (CONTROLLER + LOW COUPLING)
│           └── main/                     # Classe principal
│               └── SistemaVendasJogos.java # Demonstração do sistema
└── README.md                             # Este arquivo
```

### Justificativa da Organização (Princípios GRASP):

- **model/**: Contém as classes de domínio com **HIGH COHESION** - cada classe tem responsabilidades bem definidas
- **controller/**: Implementa o padrão **CONTROLLER** - coordena operações sem lógica de negócio
- **main/**: Classe de demonstração que utiliza **LOW COUPLING** - depende apenas das interfaces públicas

## Como Executar

1. Compile todos os arquivos Java (a partir do diretório raiz do projeto):
```bash
javac com/jogo/projeto/model/*.java com/jogo/projeto/controller/*.java com/jogo/projeto/main/*.java
```

Ou compile recursivamente:
```bash
javac com/jogo/projeto/**/*.java
```

2. Execute a classe principal:
```bash
java com.jogo.projeto.main.SistemaVendasJogos
```

**Nota:** 
- As classes estão organizadas em packages específicos por responsabilidade
- A estrutura de pastas segue a convenção Java para packages
- Execute os comandos a partir do diretório raiz do projeto (onde está o README.md)
- Esta organização **reforça os princípios GRASP** ao separar claramente as responsabilidades

## Funcionalidades Demonstradas

1. **Listagem de jogos disponíveis** - Demonstra HIGH COHESION
2. **Criação de nova venda** - Demonstra CONTROLLER
3. **Adição de itens à venda** - Demonstra CREATOR e LOW COUPLING
4. **Consulta de venda** - Demonstra CONTROLLER e HIGH COHESION
5. **Finalização de venda** - Demonstra coordenação entre classes
6. **Atualização de estoque** - Demonstra responsabilidades bem definidas
7. **Geração de relatórios** - Demonstra LOW COUPLING

## Comentários no Código

Cada classe contém comentários detalhados explicando:
- Quais padrões GRASP foram aplicados
- Em quais métodos/classes foram implementados
- Justificativas para as escolhas de design
- Como cada implementação atende aos princípios GRASP

## Benefícios da Implementação

- **Manutenibilidade:** Código organizado com responsabilidades bem definidas
- **Extensibilidade:** Fácil adição de novas funcionalidades
- **Testabilidade:** Classes com baixo acoplamento facilitam testes unitários
- **Reutilização:** Componentes podem ser reutilizados em outros contextos
- **Compreensibilidade:** Código mais fácil de entender e modificar
