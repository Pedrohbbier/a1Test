## Questão 1: Sistema de Relatórios

### Padrão Utilizado: Factory Method

#### Por que Factory Method?

O padrão Factory Method foi escolhido porque o problema exige criar diferentes tipos de relatórios (diário, semanal, emergencial) onde cada tipo possui regras específicas de preparação, fontes de dados distintas e formatos diferentes.

O Factory Method resolve esse problema ao:
- Delegar a criação de cada tipo de relatório para factories específicas
- Permitir adicionar novos tipos de relatórios sem modificar o código existente
- Manter o código cliente desacoplado das implementações concretas
- Respeitar o princípio Open/Closed (aberto para extensão, fechado para modificação)

Cada factory concreta (DailyReportFactory, WeeklyReportFactory, EmergencyReportFactory) é responsável por criar seu tipo específico de relatório, mantendo a lógica de criação isolada e organizada.

---

## Questão 2: Análise de Investimentos

### Padrão Utilizado: Strategy

#### Por que Strategy?

O padrão Strategy foi escolhido porque o problema exige calcular o perfil de risco de clientes usando diferentes abordagens (agressivo, moderado, conservador) onde cada abordagem utiliza fórmulas diferentes, pesos distintos e critérios próprios. Além disso, o método de cálculo deve ser escolhido dinamicamente em tempo de execução.

O Strategy resolve esse problema ao:
- Encapsular cada algoritmo de cálculo em uma classe separada
- Permitir trocar o algoritmo de cálculo em tempo de execução sem alterar o código cliente
- Eliminar estruturas condicionais complexas (if/else ou switch)
- Facilitar a adição de novos modelos de cálculo sem modificar os existentes
- Respeitar o princípio Open/Closed

O InvestmentAnalyzer (contexto) mantém uma referência para uma estratégia de cálculo e delega o processamento para ela, permitindo trocar a estratégia dinamicamente conforme necessário.

---

### Executar exercícios

**Questão 1:**
```bash
javac questao1/**/*.java questao1/*.java
java questao1.Main
```

**Questão 2:**
```bash
javac questao2/**/*.java questao2/*.java
java questao2.Main
```