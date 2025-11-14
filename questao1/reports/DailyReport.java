package questao1.reports;

public class DailyReport implements Report {

    @Override
    public void prepareData() {
        System.out.println("Coletando dados do banco operacional...");
        System.out.println("Priorizando: entregas, atrasos, metricas de desempenho");
        System.out.println("Periodo: Ultimas 24 horas");
    }

    @Override
    public void generate() {
        System.out.println("Gerando relatorio em formato CSV");
        System.out.println("Incluindo graficos: linha do tempo de entregas, taxa de eficiencia");
        System.out.println("Relatorio gerado com sucesso!");
    }

    @Override
    public String getType() {
        return "Relatorio Diario";
    }
}
