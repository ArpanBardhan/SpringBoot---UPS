package com.UPSBATCH.EmpManagement.Service;

import com.UPSBATCH.EmpManagement.DTO.EmployeeDTO;
import com.UPSBATCH.EmpManagement.Entity.Employee;
import com.UPSBATCH.EmpManagement.repository.EmpRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    //mocking object -> creates fake objects
    @Mock
    EmpRepository empRepository;

    @InjectMocks
    EmployeeServiceImpl employeeService;

    @Test
    void createEmployee() {
        Employee employee = new Employee();
        employee.setId(1);
        employee.setName("Arpan");
        employee.setEmail("arpan");

        Mockito.when(empRepository.save(employee)).thenReturn(employee);

        Employee savedEmployee = employeeService.createEmployee(employee);

        Assertions.assertEquals("Arpax", savedEmployee.getName());
        assertEquals(1,savedEmployee.getId());
        assertEquals("arpan@mail.com", savedEmployee.getEmail());

        assertNotNull(savedEmployee);


    }

    @Test
    void getAll() {
        Employee e1 = new Employee();
        e1.setId(1);
        e1.setName("Alice");
        e1.setEmail("alice@mail.com");
        e1.setBranch("Human Resource");

        Employee e2 = new Employee();
        e2.setId(2);
        e2.setName("Bob");
        e2.setEmail("bob@mail.com");
        e2.setBranch("Finance");

        Mockito.when(empRepository.findAll()).thenReturn(Arrays.asList(e1, e2));

        List<EmployeeDTO> employeeList = employeeService.getAll();

        assertNotNull(employeeList);
        assertEquals("Alice", employeeList.get(0));

    }

    @Test
    void testCreateEmployee() {
    }

    @Test
    void getById() {
        Employee employee = new Employee();
        employee.setId(1);
        employee.setName("Arpan");
        employee.setEmail("arpan");


        Mockito.when(empRepository.getById(1)).thenReturn(employee);

        EmployeeDTO employee1 = employeeService.getById(1);

        assertEquals("Arpan", employee1.getName());
        assertEquals(1,employee1.getId());
        assertNotNull(employee1);
    }

    @Test
    void deleteById() {
        Employee employee = new Employee();
        employee.setId(1);
        employee.setName("Arpan");
        employee.setEmail("arpan");

        employeeService.deleteById(1);
        Mockito.verify(empRepository, Mockito.times(1)).deleteById(1);

    }

    @Test
    void updateById() {
//        Employee employee = new Employee();
//        employee.setId(1);
//        employee.setName("Arpan");
//        employee.setEmail("arpan");
//
//        Employee employee2 = new Employee();
//        employee2.setName("Alex");
//        employee2.setEmail("alex");
//
//        employeeService.updateById(1,employee2);
//        Mockito.verify(empRepository.)

    }

    @Test
    void findByName() {
        Employee employee = new Employee();
        employee.setId(1);
        employee.setName("Arpan");
        employee.setEmail("arpan");

        Mockito.when(empRepository.findByName("Arpan")).thenReturn(Arrays.asList(employee));

        List<Employee> employeeList = employeeService.findByName("Arpan");

        assertEquals("Arpan",employeeList);
        assertNotNull(employeeList);
    }

    @Test
    void addEmpList() {

        Employee e1 = new Employee();
        e1.setId(1);
        e1.setName("Alice");
        e1.setEmail("alice@mail.com");
        e1.setBranch("Human Resource");

        Employee e2 = new Employee();
        e2.setId(2);
        e2.setName("Bob");
        e2.setEmail("bob@mail.com");
        e2.setBranch("Finance");

        List<Employee> employeeList = Arrays.asList(e1,e2);

        Mockito.when(empRepository.saveAll(employeeList)).thenReturn(employeeList);

        List<Employee> employeeList1 = employeeService.addEmpList(employeeList);

        Assertions.assertEquals(employeeList1,employeeList);

    }
}