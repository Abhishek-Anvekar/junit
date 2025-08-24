package com.javaguides.spring_boot_testing.service.impl;

import com.javaguides.spring_boot_testing.entity.Employee;
import com.javaguides.spring_boot_testing.repository.EmployeeRepository;
import com.javaguides.spring_boot_testing.service.EmployeeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.BDDMockito;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@SpringBootTest
class EmployeeServiceImplTestBackupMockitoMethodBased { //Here we used Mockito.mock() method to mock object

    private EmployeeRepository employeeRepository;
    private EmployeeService employeeService;
//    private Employee employee;

    @BeforeEach
    public void setup(){
        employeeRepository = Mockito.mock(EmployeeRepository.class);
        employeeService = new EmployeeServiceImpl(employeeRepository);
    }

    //Junit test for save Employee
    @DisplayName("Junit test for save Employee")
    @Test
    public void givenEmployeeObject_whenSaveEmployee_thenReturnEmployeeObject(){

        //given
        Employee employee = Employee.builder()
                .id(1L)
                .firstName("Ram")
                .lastName("Ram")
                .email("ram@gmail.com")
                .build();
        //-------using BDDMockito class - Behavior-Driven Development.
        BDDMockito.given(employeeRepository.findByEmail(employee.getEmail())).willReturn(Optional.empty());
        BDDMockito.given(employeeRepository.save(employee)).willReturn(employee);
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


}