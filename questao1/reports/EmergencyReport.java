package questao1.reports;

public class EmergencyReport implements Report {

    @Override
    public void prepareData() {
        System.out.println("Acessando sistemas de monitoramento em tempo real...");
        System.out.println("Priorizando: alertas criticos, incidentes, falhas");
        System.out.println("Filtrando apenas eventos de prioridade ALTA e CRITICA");
    }

    @Override
    public void generate() {
        System.out.println("Gerando relatorio em formato JSON para automacao");
        System.out.println("Incluindo: linha do tempo de incidentes, areas afetadas, itens de acao");
        System.out.println("Enviando notificacoes para equipe de resposta emergencial");
        System.out.println("Relatorio gerado com sucesso!");
    }

    @Override
    public String getType() {
        return "Relatorio Emergencial";
    }
}
