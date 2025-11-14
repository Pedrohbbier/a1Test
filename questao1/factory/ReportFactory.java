package questao1.factory;

import questao1.reports.Report;

public abstract class ReportFactory {

    public abstract Report createReport();

    public void processReport() {
        Report report = createReport();

        System.out.println("=== Processando " + report.getType() + " ===");
        report.prepareData();
        report.generate();
    }
}
