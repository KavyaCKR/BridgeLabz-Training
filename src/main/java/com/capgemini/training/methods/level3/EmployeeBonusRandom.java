package com.capgemini.training.methods.level3;

class EmployeeBonusRandom {
    public static double[][] generateEmployees() {
        double[][] employees = new double[10][2];

        for (int i = 0; i < employees.length; i++) {
            employees[i][0] = (int) (Math.random() * 90000) + 10000;
            employees[i][1] = (int) (Math.random() * 20);
        }

        return employees;
    }

    public static double[][] calculateBonus(double[][] employees) {
        double[][] result = new double[employees.length][2];

        for (int i = 0; i < employees.length; i++) {
            double salary = employees[i][0];
            double years = employees[i][1];

            double bonus;

            if (years > 5) {
                bonus = salary * 0.05;
            } else {
                bonus = salary * 0.02;
            }

            result[i][0] = salary + bonus;
            result[i][1] = bonus;
        }

        return result;
    }

    public static void displayDetails(double[][] employees,
                                      double[][] result) {
        double totalOld = 0;
        double totalNew = 0;
        double totalBonus = 0;

        System.out.println("Employee\tOld Salary\tNew Salary\tBonus");

        for (int i = 0; i < employees.length; i++) {
            totalOld += employees[i][0];
            totalNew += result[i][0];
            totalBonus += result[i][1];

            System.out.println((i + 1) + "\t\t"
                    + employees[i][0] + "\t\t"
                    + result[i][0] + "\t\t"
                    + result[i][1]);
        }

        System.out.println("Total old salary: " + totalOld);
        System.out.println("Total new salary: " + totalNew);
        System.out.println("Total bonus: " + totalBonus);
    }

    public static void main(String[] args) {
        double[][] employees = generateEmployees();
        double[][] result = calculateBonus(employees);

        displayDetails(employees, result);
    }
}
