package questao2.strategies;

import questao2.model.Client;

public class AggressiveStrategy implements RiskCalculationStrategy {

    @Override
    public double calculateRiskScore(Client client) {
        double score = 0.0;

        // Alta renda mensal aumenta a tolerância ao risco (peso 40%)
        double incomeScore = Math.min(client.getMonthlyIncome() / 1000.0, 40.0);
        score += incomeScore;

        // Investimentos atuais aumentam experiência (peso 30%)
        double investmentScore = Math.min(client.getCurrentInvestments() / 5000.0, 30.0);
        score += investmentScore;

        // Idade: quanto mais jovem, maior a tolerância (peso 20%)
        double ageScore = Math.max(0, 20 - (client.getAge() - 20) * 0.3);
        score += ageScore;

        // Fundo de emergência tem peso menor nesta estratégia (peso 10%)
        if (client.hasEmergencyFund()) {
            score += 10.0;
        } else {
            score += 5.0; // Penalidade menor
        }

        System.out.println("  Pontuacao Renda: " + String.format("%.2f", incomeScore) + "/40");
        System.out.println("  Pontuacao Investimentos: " + String.format("%.2f", investmentScore) + "/30");
        System.out.println("  Pontuacao Idade: " + String.format("%.2f", ageScore) + "/20");
        System.out.println("  Fundo Emergencia: " + (client.hasEmergencyFund() ? "10.0" : "5.0") + "/10");

        return Math.min(score, 100.0);
    }

    @Override
    public String getStrategyName() {
        return "Modelo Agressivo";
    }

    @Override
    public String getRecommendation(double riskScore) {
        if (riskScore >= 70) {
            return "ALTA TOLERANCIA AO RISCO: Recomendado 70% acoes, 20% investimentos alternativos, 10% renda fixa";
        } else if (riskScore >= 50) {
            return "RISCO MODERADO-ALTO: Recomendado 60% acoes, 30% fundos mistos, 10% renda fixa";
        } else {
            return "RISCO MODERADO: Considere construir mais capacidade financeira antes de investimentos agressivos";
        }
    }
}
