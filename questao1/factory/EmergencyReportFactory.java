package questao1.factory;

import questao1.reports.EmergencyReport;
import questao1.reports.Report;

public class EmergencyReportFactory extends ReportFactory {

    @Override
    public Report createReport() {
        return new EmergencyReport();
    }
}
