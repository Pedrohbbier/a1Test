package questao1.factory;

import questao1.reports.DailyReport;
import questao1.reports.Report;

public class DailyReportFactory extends ReportFactory {

    @Override
    public Report createReport() {
        return new DailyReport();
    }
}
