package com.javaguides.spring_boot_testing.Controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.javaguides.spring_boot_testing.entity.Employee;
import com.javaguides.spring_boot_testing.service.EmployeeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.util.List;
import java.util.Optional;

import static org.hamcrest.CoreMatchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeService employeeService;

    @Autowired
    private ObjectMapper objectMapper; // to serialize or de-serialize java object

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

    //Junit test for CreateEmployee
    @DisplayName("Junit test for CreateEmployee")
    @Test
    public void givenEmployeeObject_whenCreateEmployee_thenReturnSavedEmployee() throws Exception {
        //given
        given(employeeService.saveEmployee(any(Employee.class))).willReturn(employee);
        //when
        ResultActions response = mockMvc.perform(post("/api/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(employee))
        );

        //then
        response.andDo(print()) // to print response of the API in console. otherwise ignore this first statement
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.firstName",
                        is(employee.getFirstName())))
                .andExpect(jsonPath("$.lastName",
                        is(employee.getLastName())))
                .andExpect(jsonPath("$.email",
                        is(employee.getEmail())));

    }

    //Junit test for getAllEmployee
    @DisplayName("Junit test for getAllEmployee")
    @Test
    public void givenEmployeeList_whenGetAllEmployees_thenReturnsEmployeeList() throws Exception {
        //given
        Employee employee1 = Employee.builder()
                .id(2L)
                .firstName("tony")
                .lastName("stark")
                .email("tony@gmail.com")
                .build();

        List<Employee> allEmployees = List.of(employee, employee1);

        given(employeeService.getAllEmployee()).willReturn(allEmployees);
        //when
        ResultActions response = mockMvc.perform(get("/api/employees"));

        //then
        response.andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()",
                        is(allEmployees.size())));

    }

    //Junit test for getEmployeeById - positive scenario with valid id
    @DisplayName("Junit test for getEmployeeById")
    @Test
    public void givenEmployeeId_whenGetEmployeeById_thenReturnEmployeeObject() throws Exception {
        //given
        long employeeId = 1L;
        given(employeeService.getEmployeeById(employeeId)).willReturn(Optional.of(employee));
        //when
        ResultActions response = mockMvc.perform(get("/api/employees/{id}",employeeId));
        //then
        response.andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName",
                        is(employee.getFirstName())))
                .andExpect(jsonPath("$.lastName",
                        is(employee.getLastName())))
                .andExpect(jsonPath("$.email",
                        is(employee.getEmail())));

    }

    //Junit test for getEmployeeById - negative scenario with invalid id
    @DisplayName("Junit test for getEmployeeById negative scenario")
    @Test
    public void givenInvalidEmployeeId_whenGetEmployeeById_thenReturnEmpty() throws Exception {
        //given
        long employeeId = 2L;
        given(employeeService.getEmployeeById(employeeId)).willReturn(Optional.empty());
        //when
        ResultActions response = mockMvc.perform(get("/api/employees/{id}",employeeId));
        //then
        response.andDo(print())
                .andExpect(status().isNotFound());

    }

    //Junit test for updateEmployee - positive scenario with valid id
    @DisplayName("Junit test for updateEmployee positive scenario")
    @Test
    public void givenUpdatedEmployee_whenUpdateEmployee_thenReturnUpdatedEmployeeObject() throws Exception {
        //given
        long employeeId = 1L;

        Employee updatedEmployee = Employee.builder()
                .firstName("tony")
                .lastName("stark")
                .email("tony@gmail.com")
                .build();

        given(employeeService.getEmployeeById(employeeId)).willReturn(Optional.of(employee));
//        employee.setFirstName(updatedEmployee.getFirstName());
//        employee.setLastName(updatedEmployee.getLastName());
//        employee.setEmail(updatedEmployee.getEmail());

        given(employeeService.updateEmployee(employee)).willReturn(employee);
        //when
        ResultActions response = mockMvc.perform(put("/api/employees/{id}", employeeId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updatedEmployee))// give RequestBody here that we are giving to updateEmployee method
        );
        //then
        response.andDo(MockMvcResultHandlers.print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName", //this value we got from response(updated response from db)
                        is(updatedEmployee.getFirstName()))) //this object we gave to update in db
                .andExpect(jsonPath("$.lastName",
                        is(updatedEmployee.getLastName())))
                .andExpect(jsonPath("$.email",
                        is(updatedEmployee.getEmail())));
    }

    //Junit test for updateEmployee - negative scenario with invalid id
    @DisplayName("Junit test for updateEmployee negative scenario")
    @Test
    public void givenInvalidEmployeeId_whenUpdateEmployee_thenReturnStatus404() throws Exception {
        //given
        long employeeId = 2L;

        Employee updatedEmployee = Employee.builder()
                .firstName("tony")
                .lastName("stark")
                .email("tony@gmail.com")
                .build();

        given(employeeService.getEmployeeById(employeeId)).willReturn(Optional.empty());
//        employee.setFirstName(updatedEmployee.getFirstName());
//        employee.setLastName(updatedEmployee.getLastName());
//        employee.setEmail(updatedEmployee.getEmail());

        given(employeeService.updateEmployee(employee)).willReturn(employee);
        //when
        ResultActions response = mockMvc.perform(put("/api/employees/{id}", employeeId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updatedEmployee))// give RequestBody here that we are giving to updateEmployee method
        );
        //then
        response.andDo(MockMvcResultHandlers.print())
                .andExpect(status().isNotFound());
    }

    //Junit test for deleteEmployeeById
    @DisplayName("Junit test for deleteEmployeeById")
    @Test
    public void givenEmployeeId_whenDeleteEmployeeById_thenDeleteEmployee() throws Exception {
        //given
        long employeeId = 1L;
        willDoNothing().given(employeeService).deleteEmployee(employeeId);
        //when
        ResultActions response = mockMvc.perform(delete("/api/employees/{id}", employeeId));
        //then
        response.andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

}