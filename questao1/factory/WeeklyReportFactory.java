package questao1.factory;

import questao1.reports.WeeklyReport;
import questao1.reports.Report;

public class WeeklyReportFactory extends ReportFactory {

    @Override
    public Report createReport() {
        return new WeeklyReport();
    }
}
