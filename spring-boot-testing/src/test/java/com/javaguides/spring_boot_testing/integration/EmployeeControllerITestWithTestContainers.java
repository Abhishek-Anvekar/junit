package com.javaguides.spring_boot_testing.integration;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.javaguides.spring_boot_testing.entity.Employee;
import com.javaguides.spring_boot_testing.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.List;

import static org.hamcrest.CoreMatchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
//@Testcontainers
class EmployeeControllerITestWithTestContainers extends AbstractContainerBaseTest{

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private Employee employee;

    @BeforeEach
    void setup(){
        employeeRepository.deleteAll(); //in order to keep clean setup for each and every junit test

        employee = Employee.builder()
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
        employeeRepository.saveAll(allEmployees);// previous data is removed from database due to employeeRepository.deleteAll() we used in setup() method. so that will clean before each and every test case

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
//        long employeeId = 1L  //------>use employee.getId() instead of employeeId because setup() method will delete data from db so this employeeId will not present when you testing this test case. if your setup() method running before each test then it will delete each data and will create new data with different id i.e it will increase id in database
        employeeRepository.save(employee);
        //when
        ResultActions response = mockMvc.perform(get("/api/employees/{id}",employee.getId()));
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
        long employeeId = 1L; // ---> here it will work for us because we want id which is not present in db for negative test case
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
        employeeRepository.save(employee);

        Employee updatedEmployee = Employee.builder()
                .firstName("tony")
                .lastName("stark")
                .email("tony@gmail.com")
                .build();

        //when
        ResultActions response = mockMvc.perform(put("/api/employees/{id}", employee.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updatedEmployee))// give RequestBody here that we are giving to updateEmployee method to update
        );
        //then
        response.andDo(MockMvcResultHandlers.print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName",
                        is(updatedEmployee.getFirstName())))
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
        long employeeId = 1L;

        Employee updatedEmployee = Employee.builder()
                .firstName("tony")
                .lastName("stark")
                .email("tony@gmail.com")
                .build();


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
        employeeRepository.save(employee);
        //when
        ResultActions response = mockMvc.perform(delete("/api/employees/{id}", employee.getId()));
        //then
        response.andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isOk());
    }

}