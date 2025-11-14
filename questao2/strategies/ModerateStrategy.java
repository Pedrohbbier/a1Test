package questao2.strategies;

import questao2.model.Client;

public class ModerateStrategy implements RiskCalculationStrategy {

    @Override
    public double calculateRiskScore(Client client) {
        double score = 0.0;

        // Renda mensal com peso equilibrado (peso 25%)
        double incomeScore = Math.min(client.getMonthlyIncome() / 1200.0, 25.0);
        score += incomeScore;

        // Investimentos atuais (peso 25%)
        double investmentScore = Math.min(client.getCurrentInvestments() / 4000.0, 25.0);
        score += investmentScore;

        // Idade: preferência por perfil maduro (peso 25%)
        double ageScore = 25.0;
        if (client.getAge() < 30) {
            ageScore = 15.0; // Jovens demais podem ser impulsivos
        } else if (client.getAge() > 60) {
            ageScore = 10.0; // Mais velhos precisam de mais segurança
        }
        score += ageScore;

        // Fundo de emergência é crucial (peso 25%)
        if (client.hasEmergencyFund()) {
            score += 25.0;
        } else {
            score += 5.0; // Penalidade significativa
        }

        System.out.println("  Pontuacao Renda: " + String.format("%.2f", incomeScore) + "/25");
        System.out.println("  Pontuacao Investimentos: " + String.format("%.2f", investmentScore) + "/25");
        System.out.println("  Pontuacao Idade: " + String.format("%.2f", ageScore) + "/25");
        System.out.println("  Fundo Emergencia: " + (client.hasEmergencyFund() ? "25.0" : "5.0") + "/25");

        return Math.min(score, 100.0);
    }

    @Override
    public String getStrategyName() {
        return "Modelo Moderado";
    }

    @Override
    public String getRecommendation(double riskScore) {
        if (riskScore >= 70) {
            return "CRESCIMENTO BALANCEADO: Recomendado 50% acoes, 30% titulos, 20% fundos mistos";
        } else if (riskScore >= 50) {
            return "CRESCIMENTO CONSERVADOR: Recomendado 40% acoes, 40% titulos, 20% renda fixa";
        } else {
            return "PRESERVACAO DE CAPITAL: Foco em construir fundo emergencial e investimentos estaveis";
        }
    }
}
