package questao2.model;

public class Client {
    private String name;
    private double monthlyIncome;
    private double currentInvestments;
    private int age;
    private boolean hasEmergencyFund;

    public Client(String name, double monthlyIncome, double currentInvestments, int age, boolean hasEmergencyFund) {
        this.name = name;
        this.monthlyIncome = monthlyIncome;
        this.currentInvestments = currentInvestments;
        this.age = age;
        this.hasEmergencyFund = hasEmergencyFund;
    }

    // Getters
    public String getName() {
        return name;
    }

    public double getMonthlyIncome() {
        return monthlyIncome;
    }

    public double getCurrentInvestments() {
        return currentInvestments;
    }

    public int getAge() {
        return age;
    }

    public boolean hasEmergencyFund() {
        return hasEmergencyFund;
    }

    @Override
    public String toString() {
        return "Client{" +
                "name='" + name + '\'' +
                ", monthlyIncome=" + monthlyIncome +
                ", currentInvestments=" + currentInvestments +
                ", age=" + age +
                ", hasEmergencyFund=" + hasEmergencyFund +
                '}';
    }
}
