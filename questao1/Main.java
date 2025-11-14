package questao1;

import questao1.factory.DailyReportFactory;
import questao1.factory.WeeklyReportFactory;
import questao1.factory.EmergencyReportFactory;
import questao1.factory.ReportFactory;

public class Main {

    public static void main(String[] args) {
        System.out.println("SISTEMA DE RELATORIOS - PADRAO FACTORY METHOD");
        System.out.println();

        ReportFactory dailyFactory = new DailyReportFactory();
        dailyFactory.processReport();
        System.out.println();

        ReportFactory weeklyFactory = new WeeklyReportFactory();
        weeklyFactory.processReport();
        System.out.println();

        ReportFactory emergencyFactory = new EmergencyReportFactory();
        emergencyFactory.processReport();
        System.out.println();
    }
}
