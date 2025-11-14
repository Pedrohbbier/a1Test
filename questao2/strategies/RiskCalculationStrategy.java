package questao2.strategies;

import questao2.model.Client;

public interface RiskCalculationStrategy {

    double calculateRiskScore(Client client);

    /**
     * Retorna o nome da estratégia de cálculo.
     */
    String getStrategyName();

    /**
     * Retorna recomendações baseadas no score calculado.
     */
    String getRecommendation(double riskScore);
}
