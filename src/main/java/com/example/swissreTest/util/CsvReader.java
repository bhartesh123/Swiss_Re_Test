package com.example.swissreTest.util;

import com.example.swissreTest.model.Employee;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class CsvReader {
    
    public List<Employee> readEmployees(String filePath) throws IOException {
        List<Employee> employees = new ArrayList<>();
        BufferedReader br = null;
        
        try {
            // Try to read from classpath first
            InputStream is = getClass().getClassLoader().getResourceAsStream(filePath);
            if (is != null) {
                br = new BufferedReader(new InputStreamReader(is));
            } else {
                // Fall back to file system
                br = new BufferedReader(new FileReader(filePath));
            }
            
            String line = br.readLine(); // Skip header
            
            while ((line = br.readLine()) != null) {
                String[] fields = line.split(",", -1);
                if (fields.length == 5) {
                    String id = fields[0].trim();
                    String firstName = fields[1].trim();
                    String lastName = fields[2].trim();
                    double salary = Double.parseDouble(fields[3].trim());
                    String managerId = fields[4].trim().isEmpty() ? null : fields[4].trim();
                    
                    employees.add(new Employee(id, firstName, lastName, salary, managerId));
                }
            }
        } finally {
            if (br != null) {
                br.close();
            }
        }
        
        return employees;
    }
}
