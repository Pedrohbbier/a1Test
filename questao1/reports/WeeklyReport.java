package questao1.reports;

public class WeeklyReport implements Report {

    @Override
    public void prepareData() {
        System.out.println("Agregando dados dos ultimos 7 dias...");
        System.out.println("Priorizando: tendencias, comparacoes, metricas de crescimento");
        System.out.println("Calculando medias semanais e variacoes");
    }

    @Override
    public void generate() {
        System.out.println("Gerando relatorio em formato PDF");
        System.out.println("Incluindo graficos: tendencias semanais, analise comparativa");
        System.out.println("Adicionando resumo executivo");
        System.out.println("Relatorio gerado com sucesso!");
    }

    @Override
    public String getType() {
        return "Relatorio Semanal";
    }
}
