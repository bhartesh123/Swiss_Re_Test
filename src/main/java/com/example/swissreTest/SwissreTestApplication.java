package com.example.swissreTest;

import com.example.swissreTest.model.Employee;
import com.example.swissreTest.service.EmployeeService;
import com.example.swissreTest.util.CsvReader;
import java.util.List;

public class SwissreTestApplication {

    public static void main(String[] args) {
        // Default to employees.csv in resources if no argument provided
        String filePath = args.length > 0 ? args[0] : "employees.csv";
        System.out.println("File path:"+filePath);
        try {
            CsvReader csvReader = new CsvReader();
            List<Employee> employees = csvReader.readEmployees(filePath);
            
            if (employees.isEmpty()) {
                System.out.println("No employees found in the file.");
                System.exit(1);
            }
            
            System.out.println("Analyzing " + employees.size() + " employees from: " + filePath);
            System.out.println();
            
            EmployeeService service = new EmployeeService(employees);
            service.analyzeAndReport();
            
        } catch (Exception e) {
            System.err.println("Error processing file: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}
