package com.example.swissreTest.util;

import com.example.swissreTest.model.Employee;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class CsvReaderTest {

    @Test
    void testReadEmployees() throws IOException {
        CsvReader reader = new CsvReader();
        List<Employee> employees = reader.readEmployees("src/test/resources/test-employees.csv");
        
        assertNotNull(employees);
        assertEquals(10, employees.size());
        
        Employee ceo = employees.get(0);
        assertEquals("1", ceo.getId());
        assertEquals("CEO", ceo.getFirstName());
        assertEquals("Person", ceo.getLastName());
        assertEquals(100000, ceo.getSalary());
        assertTrue(ceo.isCEO());
    }

    @Test
    void testReadEmployeesWithManager() throws IOException {
        CsvReader reader = new CsvReader();
        List<Employee> employees = reader.readEmployees("src/test/resources/test-employees.csv");
        
        Employee manager = employees.get(1);
        assertEquals("2", manager.getId());
        assertEquals("1", manager.getManagerId());
        assertFalse(manager.isCEO());
    }
}
