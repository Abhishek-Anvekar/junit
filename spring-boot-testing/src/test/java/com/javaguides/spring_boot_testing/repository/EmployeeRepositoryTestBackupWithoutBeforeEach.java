package com.javaguides.spring_boot_testing.repository;

import com.javaguides.spring_boot_testing.entity.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class EmployeeRepositoryTestBackupWithoutBeforeEach {

    @Autowired
    private EmployeeRepository employeeRepository;

    //Junit test for save employee operation
    @DisplayName("Junit test for save employee operation")
    @Test
    public void givenEmployeeObject_whenSave_thenSavedEmployee(){
        //Given - Precondition or setup
        Employee employee = Employee.builder()
                .firstName("Abhi")
                .lastName("Anvekar")
                .email("abhi@gmail.com")
                .build();
        //When - action or behaviour that we are going to test
        Employee savedEmployee = employeeRepository.save(employee);
        //then - verify the output
        assertThat(savedEmployee).isNotNull(); // from AssertJ library
        assertThat(savedEmployee.getId()).isGreaterThan(0);
        //-----------Equivalent code for Assert library (optional - choose any one library)
        assertNotNull(savedEmployee);
        assertTrue(savedEmployee.getId() >0);
    }

    // Junit test for getAllEmployee operation
    @DisplayName("Junit test for getAllEmployee operation")
    @Test
    public void givenEmployeeList_whenFindAllAll_thenEmployeeList(){
        //Given - Precondition or setup
        Employee employee = Employee.builder()
                .firstName("Abhi")
                .lastName("Anvekar")
                .email("abhi@gmail.com")
                .build();

        Employee employee1 = Employee.builder()
                .firstName("Ram")
                .lastName("ram")
                .email("ram@gmail.com")
                .build();
        List<Employee> expectedEmployeeList = employeeRepository.saveAll(List.of(employee, employee1));

        //When - action or behaviour that we are going to test
        List<Employee> actualEmployeeList = employeeRepository.findAll();
        //then - verify the output
        assertThat(actualEmployeeList.size()).isEqualTo(2);
        assertThat(actualEmployeeList).isNotNull();
        //-----------Equivalent code for Assert library (optional - choose any one library)
        assertEquals(2, actualEmployeeList.size());
        assertNotNull(actualEmployeeList);
        assertIterableEquals(expectedEmployeeList, actualEmployeeList);
    }

    //Junit test for getEmployeeById operation
    @DisplayName("Junit test for getEmployeeById operation")
    @Test
    public void givenEmployeeObject_whenFindById_thenReturnEmployeeObject(){
        //Given
        Employee employee = Employee.builder()
                .firstName("Ram")
                .lastName("ram")
                .email("ram@gmail.com")
                .build();
        employeeRepository.save(employee);
        //when
        Employee actualEmployee = employeeRepository.findById(employee.getId()).get();
        //then
        assertThat(actualEmployee.getId()).isEqualTo(1);
        assertThat(actualEmployee.getFirstName()).isEqualTo("Ram");
        //-----------Equivalent code for Assert library (optional - choose any one library)
        assertEquals(employee.getFirstName(),actualEmployee.getFirstName());
        assertEquals(1, actualEmployee.getId());
    }

    //Junit test for FindByEmail operation
    @DisplayName("Junit test for FindByEmail operation")
    @Test
    public void givenEmployeeEmail_whenFindByEmail_thenReturnEmployeeObject(){
        //Given
        Employee employee = Employee.builder()
                .firstName("Ram")
                .lastName("ram")
                .email("ram@gmail.com")
                .build();
        employeeRepository.save(employee);
        //when
        Employee actualEmployee = employeeRepository.findByEmail(employee.getEmail()).get();
        //then
        assertThat(actualEmployee).isNotNull();
        assertThat(actualEmployee.getEmail()).isEqualTo(employee.getEmail());
        //-----------Equivalent code for Assert library (optional - choose any one library)
        assertNotNull(actualEmployee);
        assertEquals(employee.getEmail(),actualEmployee.getEmail());
    }

    //Junit test for FindByEmail operation
    @DisplayName("Junit test for updateById operation")
    @Test
    public void givenEmployeeObject_whenUpdateEmployee_thenReturnUpdatedEmployee() {
        //Given
        Employee employee = Employee.builder()
                .firstName("Ram")
                .lastName("ram")
                .email("ram@gmail.com")
                .build();
        employeeRepository.save(employee);

        //when
        Employee employeeFromDB = employeeRepository.findById(employee.getId()).get();
        employeeFromDB.setFirstName("Hanuman");
        Employee updatedEmployee = employeeRepository.save(employeeFromDB);

        //then
        assertThat(updatedEmployee.getFirstName()).isEqualTo("Hanuman");
    }

    //Junit test for FindByEmail operation
    @DisplayName("Junit test for deleteById operation")
    @Test
    public void givenEmployeeObject_whenDeleteEmployee_thenDeleteEmployee() {
        //Given
        Employee employee = Employee.builder()
                .firstName("Ram")
                .lastName("ram")
                .email("ram@gmail.com")
                .build();
        employeeRepository.save(employee);
        //when
        employeeRepository.deleteById(employee.getId());
        Optional<Employee> employeeOptional = employeeRepository.findById(employee.getId());
        //then
        assertThat(employeeOptional).isEmpty();
        //-----------Equivalent code for Assert library (optional - choose any one library)
        assertTrue(employeeOptional.isEmpty());

    }

    //Junit test for custom query using JPQL with index params
    @DisplayName("Junit test for custom query using JPQL with index params")
    @Test
    public void givenFirstNameAndLastName_whenFindByJPQL_thenReturnEmployee() {
        //Given
        Employee employee = Employee.builder()
                .firstName("Ram")
                .lastName("Hanuman")
                .email("ram@gmail.com")
                .build();
        employeeRepository.save(employee);
        String firstname = "Ram";
        String lastname = "Hanuman";
        //when
        Employee employeeFromDB = employeeRepository.findByJPQL(firstname, lastname);
        //then
        assertThat(employeeFromDB).isNotNull();
        assertThat(employeeFromDB.getFirstName()).isEqualTo(employee.getFirstName());
        assertThat(employeeFromDB.getLastName()).isEqualTo(employee.getLastName());
    }

    //Junit test for custom query using JPQL with named params
    @DisplayName("Junit test for custom query using JPQL with named params")
    @Test
    public void givenFirstNameAndLastName_whenFindByJPQLNamedParam_thenReturnEmployee() {
        //Given
        Employee employee = Employee.builder()
                .firstName("Ram")
                .lastName("Hanuman")
                .email("ram@gmail.com")
                .build();
        employeeRepository.save(employee);
        String firstname = "Ram";
        String lastname = "Hanuman";
        //when
        Employee employeeFromDB = employeeRepository.findByJPQLNamedParam(firstname, lastname);
        //then
        assertThat(employeeFromDB).isNotNull();
        assertThat(employeeFromDB.getFirstName()).isEqualTo(employee.getFirstName());
        assertThat(employeeFromDB.getLastName()).isEqualTo(employee.getLastName());
    }

    //Junit test for custom query using NativeSQL with index params
    @DisplayName("Junit test for custom query using NativeSQL with index params")
    @Test
    public void givenFirstNameAndLastName_whenFindByNativeSQLIndexParams_thenReturnEmployee() {
        //Given
        Employee employee = Employee.builder()
                .firstName("Ram")
                .lastName("Hanuman")
                .email("ram@gmail.com")
                .build();
        employeeRepository.save(employee);
        String firstname = "Ram";
        String lastname = "Hanuman";
        //when
        Employee employeeFromDB = employeeRepository.findByNativeSQL(firstname, lastname);
        //then
        assertThat(employeeFromDB).isNotNull();
        assertThat(employeeFromDB.getFirstName()).isEqualTo(employee.getFirstName());
        assertThat(employeeFromDB.getLastName()).isEqualTo(employee.getLastName());
    }

    //Junit test for custom query using NativeSQL with named params
    @DisplayName("Junit test for custom query using NativeSQL with named params")
    @Test
    public void givenFirstNameAndLastName_whenFindByNativeSQLNamedParams_thenReturnEmployee() {
        //Given
        Employee employee = Employee.builder()
                .firstName("Ram")
                .lastName("Hanuman")
                .email("ram@gmail.com")
                .build();
        employeeRepository.save(employee);
        String firstname = "Ram";
        String lastname = "Hanuman";
        //when
        Employee employeeFromDB = employeeRepository.findByNativeSQLNamedParam(firstname, lastname);
        //then
        assertThat(employeeFromDB).isNotNull();
        assertThat(employeeFromDB.getFirstName()).isEqualTo(employee.getFirstName());
        assertThat(employeeFromDB.getLastName()).isEqualTo(employee.getLastName());
    }
}