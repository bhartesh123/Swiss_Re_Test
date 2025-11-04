package com.example.swissreTest.service;

import com.example.swissreTest.model.Employee;
import java.util.*;
import java.util.stream.Collectors;

public class EmployeeService {
    private Map<String, Employee> employeeMap;
    private Map<String, List<Employee>> subordinatesMap;

    public EmployeeService(List<Employee> employees) {
        this.employeeMap = employees.stream()
                .collect(Collectors.toMap(Employee::getId, e -> e));
        this.subordinatesMap = buildSubordinatesMap(employees);
    }

    private Map<String, List<Employee>> buildSubordinatesMap(List<Employee> employees) {
        Map<String, List<Employee>> map = new HashMap<>();
        for (Employee emp : employees) {
            if (!emp.isCEO()) {
                map.computeIfAbsent(emp.getManagerId(), k -> new ArrayList<>()).add(emp);
            }
        }
        return map;
    }

    public void analyzeAndReport() {
        System.out.println("=== Employee Analysis Report ===\n");
        reportUnderpaidManagers();
        reportOverpaidManagers();
        reportLongReportingLines();
    }

    private void reportUnderpaidManagers() {
        System.out.println("Managers earning less than they should:");
        boolean found = false;
        
        for (Employee manager : employeeMap.values()) {
            List<Employee> subordinates = subordinatesMap.get(manager.getId());
            if (subordinates != null && !subordinates.isEmpty()) {
                double avgSubordinateSalary = subordinates.stream()
                        .mapToDouble(Employee::getSalary)
                        .average()
                        .orElse(0);
                double minSalary = avgSubordinateSalary * 1.2;
                
                if (manager.getSalary() < minSalary) {
                    double shortfall = minSalary - manager.getSalary();
                    System.out.printf("  %s: earns %.2f less than minimum (current: %.2f, minimum: %.2f)%n",
                            manager.getFullName(), shortfall, manager.getSalary(), minSalary);
                    found = true;
                }
            }
        }
        
        if (!found) {
            System.out.println("  None");
        }
        System.out.println();
    }

    private void reportOverpaidManagers() {
        System.out.println("Managers earning more than they should:");
        boolean found = false;
        
        for (Employee manager : employeeMap.values()) {
            List<Employee> subordinates = subordinatesMap.get(manager.getId());
            if (subordinates != null && !subordinates.isEmpty()) {
                double avgSubordinateSalary = subordinates.stream()
                        .mapToDouble(Employee::getSalary)
                        .average()
                        .orElse(0);
                double maxSalary = avgSubordinateSalary * 1.5;
                
                if (manager.getSalary() > maxSalary) {
                    double excess = manager.getSalary() - maxSalary;
                    System.out.printf("  %s: earns %.2f more than maximum (current: %.2f, maximum: %.2f)%n",
                            manager.getFullName(), excess, manager.getSalary(), maxSalary);
                    found = true;
                }
            }
        }
        
        if (!found) {
            System.out.println("  None");
        }
        System.out.println();
    }

    private void reportLongReportingLines() {
        System.out.println("Employees with reporting line too long:");
        boolean found = false;
        
        for (Employee emp : employeeMap.values()) {
            if (!emp.isCEO()) {
                int levels = countManagerLevels(emp);
                if (levels > 4) {
                    int excess = levels - 4;
                    System.out.printf("  %s: reporting line is %d level(s) too long (total: %d levels)%n",
                            emp.getFullName(), excess, levels);
                    found = true;
                }
            }
        }
        
        if (!found) {
            System.out.println("  None");
        }
        System.out.println();
    }

    private int countManagerLevels(Employee employee) {
        int count = 0;
        String currentManagerId = employee.getManagerId();
        
        while (currentManagerId != null) {
            count++;
            Employee manager = employeeMap.get(currentManagerId);
            if (manager == null || manager.isCEO()) {
                break;
            }
            currentManagerId = manager.getManagerId();
        }
        
        return count;
    }
}
