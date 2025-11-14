package questao2;

import questao2.model.Client;
import questao2.analyzer.InvestmentAnalyzer;
import questao2.strategies.AggressiveStrategy;
import questao2.strategies.ModerateStrategy;
import questao2.strategies.ConservativeStrategy;

public class Main {

    public static void main(String[] args) {
        System.out.println("PLATAFORMA DE ANALISE DE INVESTIMENTOS");
        System.out.println("PADRAO STRATEGY");
        System.out.println();

        Client youngProfessional = new Client(
                "Joao",
                8000.0,
                15000.0,
                28,
                true
        );

        Client experiencedInvestor = new Client(
                "Maria",
                15000.0,
                120000.0,
                45,
                true
        );

        Client seniorClient = new Client(
                "Carlos",
                6000.0,
                80000.0,
                62,
                true
        );

        System.out.println("DEMO 1: Analisando o mesmo cliente com diferentes estrategias");
        System.out.println();

        InvestmentAnalyzer analyzer = new InvestmentAnalyzer(new AggressiveStrategy());
        analyzer.analyzeClient(youngProfessional);

        // Trocando a estratégia em tempo de execução
        analyzer.setStrategy(new ModerateStrategy());
        analyzer.analyzeClient(youngProfessional);

        analyzer.setStrategy(new ConservativeStrategy());
        analyzer.analyzeClient(youngProfessional);

        System.out.println("DEMO 2: Aplicando a estrategia mais adequada para cada cliente");
        System.out.println();

        // Cliente jovem com estratégia agressiva
        analyzer.setStrategy(new AggressiveStrategy());
        analyzer.analyzeClient(youngProfessional);

        // Investidor experiente com estratégia moderada
        analyzer.setStrategy(new ModerateStrategy());
        analyzer.analyzeClient(experiencedInvestor);

        // Cliente sênior com estratégia conservadora
        analyzer.setStrategy(new ConservativeStrategy());
        analyzer.analyzeClient(seniorClient);
    }
}
