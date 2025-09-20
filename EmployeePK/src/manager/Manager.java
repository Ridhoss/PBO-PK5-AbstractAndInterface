package manager;

import employeepk.Employee;
import employeepk.Sortable;
import java.util.Calendar;
import java.util.GregorianCalendar;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author RIDHO
 */
public class Manager extends Employee {

    private String secretaryName;

    public Manager(String n, double s, int d, int m, int y) {
        super(n, s, d, m, y);
        secretaryName = "";
    }

    @Override
    public void raiseSalary(double byPercent) {
        GregorianCalendar todaysDate = new GregorianCalendar();
        int currentYear = todaysDate.get(Calendar.YEAR);
        double bonus = 0.5 * (currentYear - hireYear());
        super.raiseSalary(byPercent + bonus);
    }

    @Override
    public int compare(Sortable b) {
        Employee eb = (Employee) b;

        int result = Double.compare(this.getSalary(), eb.getSalary());

        if (result != 0) {
            return result;
        }

        if (b instanceof Manager && !(this instanceof Manager)) {
            return -1;
        } else if (this instanceof Manager && !(b instanceof Manager)) {
            return 1;
        }

        return this.getName().compareTo(eb.getName());
    }

    public String getSecretaryName() {
        return secretaryName;
    }
}
