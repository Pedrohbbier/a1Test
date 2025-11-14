package questao2.strategies;

import questao2.model.Client;

public class ConservativeStrategy implements RiskCalculationStrategy {

    @Override
    public double calculateRiskScore(Client client) {
        double score = 0.0;

        // Renda mensal com foco em estabilidade (peso 20%)
        double incomeScore = Math.min(client.getMonthlyIncome() / 1500.0, 20.0);
        score += incomeScore;

        // Investimentos atuais indicam patrimônio (peso 20%)
        double investmentScore = Math.min(client.getCurrentInvestments() / 3000.0, 20.0);
        score += investmentScore;

        // Idade: quanto mais velho, maior a adequação ao modelo conservador (peso 20%)
        double ageScore = 0.0;
        if (client.getAge() >= 55) {
            ageScore = 20.0;
        } else if (client.getAge() >= 40) {
            ageScore = 15.0;
        } else if (client.getAge() >= 30) {
            ageScore = 10.0;
        } else {
            ageScore = 5.0; // Jovens não se beneficiam muito de estratégia conservadora
        }
        score += ageScore;

        // Fundo de emergência é ESSENCIAL (peso 40%)
        if (client.hasEmergencyFund()) {
            score += 40.0;
        } else {
            score += 0.0; // Sem fundo = inadequado para investimentos
        }

        System.out.println("  Pontuacao Renda: " + String.format("%.2f", incomeScore) + "/20");
        System.out.println("  Pontuacao Investimentos: " + String.format("%.2f", investmentScore) + "/20");
        System.out.println("  Pontuacao Idade: " + String.format("%.2f", ageScore) + "/20");
        System.out.println("  Fundo Emergencia: " + (client.hasEmergencyFund() ? "40.0" : "0.0") + "/40");

        return Math.min(score, 100.0);
    }

    @Override
    public String getStrategyName() {
        return "Modelo Conservador";
    }

    @Override
    public String getRecommendation(double riskScore) {
        if (riskScore >= 70) {
            return "PRESERVACAO DE CAPITAL: Recomendado 20% acoes, 50% titulos, 30% renda fixa/tesouro";
        } else if (riskScore >= 50) {
            return "ULTRA CONSERVADOR: Recomendado 10% acoes, 40% titulos, 50% renda fixa/tesouro";
        } else {
            return "CONSTRUA BASE PRIMEIRO: Priorize fundo emergencial e reducao de dividas antes de investir";
        }
    }
}
