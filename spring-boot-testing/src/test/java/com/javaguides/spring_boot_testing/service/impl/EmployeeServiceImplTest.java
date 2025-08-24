package com.javaguides.spring_boot_testing.service.impl;

import com.javaguides.spring_boot_testing.Exception.ResourceNotFoundException;
import com.javaguides.spring_boot_testing.entity.Employee;
import com.javaguides.spring_boot_testing.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.willDoNothing;
import static org.mockito.Mockito.*;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest { //Here we used Mockito annotations to mock object

    @Mock
    private EmployeeRepository employeeRepository;
    @InjectMocks
    private EmployeeServiceImpl employeeService;
    private Employee employee;

    @BeforeEach
    public void setup(){
        employee = Employee.builder()
                .id(1L)
                .firstName("Ram")
                .lastName("Ram")
                .email("ram@gmail.com")
                .build();
    }

    //Junit test for save Employee
    @DisplayName("Junit test for save Employee")
    @Test
    public void givenEmployeeObject_whenSaveEmployee_thenReturnEmployeeObject(){

        //given

        //-------using BDDMockito class (static import) - Behavior-Driven Development.
        given(employeeRepository.findByEmail(employee.getEmail())).willReturn(Optional.empty());
        given(employeeRepository.save(employee)).willReturn(employee);
        //-------using Mockito class
        when(employeeRepository.findByEmail(employee.getEmail())).thenReturn(Optional.empty());
        //when
        Employee savedEmployee = employeeService.saveEmployee(employee);
        //then
        assertThat(savedEmployee).isNotNull();// from AssertJ
        assertNotNull(savedEmployee);// from Assert

        //From ChatGpt - Mockito methods to assert
        verify(employeeRepository, times(1)).findByEmail(employee.getEmail());
        verify(employeeRepository, times(1)).save(employee);
    }

    //Junit test for save Employee which throws exception
    @DisplayName("Junit test for save Employee which throws exception")
    @Test
    public void givenExistingEmail_whenSaveEmployee_thenThrowsException(){

        //given

        //-------using BDDMockito class (static import) - Behavior-Driven Development.
        given(employeeRepository.findByEmail(employee.getEmail())).willReturn(Optional.of(employee));

        //-------using Mockito class
        when(employeeRepository.findByEmail(employee.getEmail())).thenReturn(Optional.of(employee));
        //when
        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class, () -> {
            employeeService.saveEmployee(employee);
        });
        //then
       verify(employeeRepository, never()).save(any(Employee.class));

        //From ChatGpt - Mockito methods to assert
        assertEquals("Employee already exist with given email : ram@gmail.com", exception.getMessage());
        verify(employeeRepository, times(1)).findByEmail(employee.getEmail());
        verify(employeeRepository, never()).save(any());
    }

    //Junit test for get All Employees
    @DisplayName("Junit test for get All Employees")
    @Test
    public void givenEmployeeList_whenGetAllEmployees_thenReturnEmployeeList() {
        //given
        Employee employee1 = Employee.builder()
                .id(2L)
                .firstName("tony")
                .lastName("stark")
                .email("tony@gmail.com")
                .build();
        given(employeeRepository.findAll()).willReturn(List.of(employee,employee1));
        //when
        List<Employee> allEmployee = employeeService.getAllEmployee();
        //then
        assertThat(allEmployee).isNotNull();
        assertThat(allEmployee.size()).isEqualTo(2);
    }

    //Junit test for get All Employees (negative scenario)
    @DisplayName("Junit test for get All Employees (negative scenario)")
    @Test
    public void givenEmptyEmployeeList_whenGetAllEmployees_thenReturnEmptyEmployeeList() {
        //given
//        Employee employee1 = Employee.builder()
//                .id(2L)
//                .firstName("tony")
//                .lastName("stark")
//                .email("tony@gmail.com")
//                .build();
        given(employeeRepository.findAll()).willReturn(Collections.emptyList());// here we're passing empty list
        //when
        List<Employee> allEmployee = employeeService.getAllEmployee();
        //then
        assertThat(allEmployee).isEmpty();
        assertThat(allEmployee.size()).isEqualTo(0);
    }

    //Junit test for get Employee by Id
    @DisplayName("Junit test for get Employee by Id")
    @Test
    public void givenEmployeeId_whenGetEmployeeById_thenReturnEmployeeObject() {
        //given
        given(employeeRepository.findById(employee.getId())).willReturn(Optional.of(employee));
        //when
        Employee employeeFromDB = employeeService.getEmployeeById(employee.getId()).get();
        //then
        assertThat(employeeFromDB).isNotNull();
        verify(employeeRepository, times(1)).findById(employee.getId());

    }

    //Junit test for get updateEmployee
    @DisplayName("Junit test for updateEmployee")
    @Test
    public void givenEmployeeObject_whenUpdateEmployee_thenReturnUpdatedEmployeeObject() {
        //given
        given(employeeRepository.save(employee)).willReturn(employee);
        employee.setEmail("tony@gmail.com");
        employee.setFirstName("tony");
        //when
        Employee updatedEmployee = employeeService.updateEmployee(employee);
        //then
        assertThat(updatedEmployee.getEmail()).isEqualTo("tony@gmail.com");
        verify(employeeRepository, times(1)).save(employee);

    }

    //Junit test for deleteEmployee
    @DisplayName("Junit test for deleteEmployee")
    @Test
    public void givenEmployeeId_whenDeleteEmployee_thenDeleteEmployeeObject() {
        //given
        willDoNothing().given(employeeRepository).deleteById(employee.getId());//syntax different for void method

        //when
        employeeService.deleteEmployee(employee.getId());
        //then
        verify(employeeRepository, times(1)).deleteById(employee.getId());

    }

}