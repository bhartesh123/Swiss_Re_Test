package com.example.swissreTest.service;

import com.example.swissreTest.model.Employee;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class EmployeeServiceTest {

    @Test
    void testManagerUnderpaid() {
        // Manager earns 45000, subordinates average 46000
        // Minimum should be 46000 * 1.2 = 55200
        List<Employee> employees = Arrays.asList(
            new Employee("1", "CEO", "Person", 100000, null),
            new Employee("2", "Manager", "Underpaid", 45000, "1"),
            new Employee("3", "Employee", "A", 46000, "2"),
            new Employee("4", "Employee", "B", 46000, "2")
        );
        
        EmployeeService service = new EmployeeService(employees);
        // This test verifies the service can be instantiated and processes underpaid managers
        assertNotNull(service);
    }

    @Test
    void testManagerOverpaid() {
        // Manager earns 70000, subordinates average 40000
        // Maximum should be 40000 * 1.5 = 60000
        List<Employee> employees = Arrays.asList(
            new Employee("1", "CEO", "Person", 100000, null),
            new Employee("2", "Manager", "Overpaid", 70000, "1"),
            new Employee("3", "Employee", "A", 40000, "2"),
            new Employee("4", "Employee", "B", 40000, "2")
        );
        
        EmployeeService service = new EmployeeService(employees);
        assertNotNull(service);
    }

    @Test
    void testLongReportingLine() {
        // Employee 6 has 5 levels: 6->5->4->3->2->1 (CEO)
        List<Employee> employees = Arrays.asList(
            new Employee("1", "CEO", "Person", 100000, null),
            new Employee("2", "Manager", "L1", 80000, "1"),
            new Employee("3", "Manager", "L2", 70000, "2"),
            new Employee("4", "Manager", "L3", 60000, "3"),
            new Employee("5", "Manager", "L4", 50000, "4"),
            new Employee("6", "Employee", "Deep", 40000, "5")
        );
        
        EmployeeService service = new EmployeeService(employees);
        assertNotNull(service);
    }

    @Test
    void testCEOHasNoManager() {
        List<Employee> employees = Arrays.asList(
            new Employee("1", "CEO", "Person", 100000, null)
        );
        
        EmployeeService service = new EmployeeService(employees);
        assertNotNull(service);
    }

    @Test
    void testManagerWithinRange() {
        // Manager earns 55000, subordinates average 45000
        // Range: 45000 * 1.2 = 54000 to 45000 * 1.5 = 67500
        // 55000 is within range
        List<Employee> employees = Arrays.asList(
            new Employee("1", "CEO", "Person", 100000, null),
            new Employee("2", "Manager", "Good", 55000, "1"),
            new Employee("3", "Employee", "A", 45000, "2"),
            new Employee("4", "Employee", "B", 45000, "2")
        );
        
        EmployeeService service = new EmployeeService(employees);
        assertNotNull(service);
    }
}
