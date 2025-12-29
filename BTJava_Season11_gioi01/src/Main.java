public class Main {
    public static void main(String[] args) {

        Employee[] employees = new Employee[3];
        employees[0] = new FullTimeEmployee(1, "An", 15000000);
        employees[1] = new PartTimeEmployee(2, "Bình", 80, 50000);
        employees[2] = new FullTimeEmployee(3, "Chi", 18000000);

        for (Employee emp : employees) {
            emp.showInfo();
            System.out.println("Lương: " + emp.calculateSalary());

            if (emp instanceof BonusEligible) {
                double bonus = ((BonusEligible) emp).calculateBonus();
                System.out.println("Thưởng: " + bonus);
            }
            System.out.println("----------------------");
        }
    }
}
