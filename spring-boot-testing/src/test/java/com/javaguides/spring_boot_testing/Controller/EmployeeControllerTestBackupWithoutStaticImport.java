package com.javaguides.spring_boot_testing.Controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.javaguides.spring_boot_testing.entity.Employee;
import com.javaguides.spring_boot_testing.service.EmployeeService;
import org.hamcrest.CoreMatchers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.util.List;

import static org.mockito.BDDMockito.given;

@WebMvcTest
class EmployeeControllerTestBackupWithoutStaticImport {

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
        given(employeeService.saveEmployee(ArgumentMatchers.any(Employee.class))).willReturn(employee);
        //when
        ResultActions response = mockMvc.perform(MockMvcRequestBuilders.post("/api/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(employee))
        );

        //then
        response.andDo(MockMvcResultHandlers.print()) // to print response of the API in console. otherwise ignore this first statement
                .andExpect(MockMvcResultMatchers.status().isCreated())
                .andExpect(MockMvcResultMatchers.jsonPath("$.firstName",
                        CoreMatchers.is(employee.getFirstName())))
                .andExpect(MockMvcResultMatchers.jsonPath("$.lastName",
                        CoreMatchers.is(employee.getLastName())))
                .andExpect(MockMvcResultMatchers.jsonPath("$.email",
                        CoreMatchers.is(employee.getEmail())));

    }

    //Junit test for CreateEmployee
    @DisplayName("Junit test for CreateEmployee")
    @Test
    public void givenEmployeeList_whenGetAllEmployees_thenReturnSEmployeeList() throws Exception {
        //given
        Employee employee1 = Employee.builder()
                .id(1L)
                .firstName("tony")
                .lastName("stark")
                .email("tony@gmail.com")
                .build();

        List<Employee> allEmployees = List.of(employee, employee1);

        given(employeeService.getAllEmployee()).willReturn(allEmployees);
        //when
        ResultActions response = mockMvc.perform(MockMvcRequestBuilders.get("/api/employees"));

        //then
        response.andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.size()",
                        CoreMatchers.is(allEmployees.size())));

    }

}