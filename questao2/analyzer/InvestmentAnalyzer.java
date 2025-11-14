package questao2.analyzer;

import questao2.model.Client;
import questao2.strategies.RiskCalculationStrategy;


public class InvestmentAnalyzer {

    private RiskCalculationStrategy strategy;

    public InvestmentAnalyzer(RiskCalculationStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(RiskCalculationStrategy strategy) {
        this.strategy = strategy;
    }

    public void analyzeClient(Client client) {
        System.out.println("Cliente: " + client.getName());
        System.out.println("Estrategia: " + strategy.getStrategyName());
        System.out.println("Dados do Cliente:");
        System.out.println("  Renda Mensal: $" + String.format("%.2f", client.getMonthlyIncome()));
        System.out.println("  Investimentos Atuais: $" + String.format("%.2f", client.getCurrentInvestments()));
        System.out.println("  Idade: " + client.getAge());
        System.out.println("  Fundo Emergencial: " + (client.hasEmergencyFund() ? "Sim" : "Nao"));
        System.out.println();
        System.out.println("Calculando Score de Risco...");

        double riskScore = strategy.calculateRiskScore(client);

        System.out.println();
        System.out.println("SCORE DE RISCO: " + String.format("%.2f", riskScore) + "/100");
        System.out.println("PERFIL: " + getRiskProfile(riskScore));
        System.out.println("RECOMENDACAO:");
        System.out.println(strategy.getRecommendation(riskScore));
        System.out.println();
    }

    private String getRiskProfile(double score) {
        if (score >= 80) {
            return "TOLERANCIA AO RISCO MUITO ALTA";
        } else if (score >= 60) {
            return "TOLERANCIA AO RISCO ALTA";
        } else if (score >= 40) {
            return "TOLERANCIA AO RISCO MODERADA";
        } else if (score >= 20) {
            return "TOLERANCIA AO RISCO BAIXA";
        } else {
            return "TOLERANCIA AO RISCO MUITO BAIXA";
        }
    }
}
