package com.javaguides.spring_boot_testing.integration;

import com.javaguides.spring_boot_testing.entity.Employee;
import com.javaguides.spring_boot_testing.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest //Refer EmployeeRepositoryTestBackupWithoutBeforeEach class for better understanding. here we refactor the code to implement @BeforeEach
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE) // this will disable in-memory database support so by default it will choose MySQL
class EmployeeRepositoryITest extends AbstractContainerBaseTest{

    @Autowired
    private EmployeeRepository employeeRepository;
    private Employee employee;

    @BeforeEach
    public void setUp(){
        employee = Employee.builder()
                .firstName("Ram")
                .lastName("Ram")
                .email("ram@gmail.com")
                .build();
    }

    //Junit test for save employee operation
    @DisplayName("Junit test for save employee operation")
    @Test
    public void givenEmployeeObject_whenSave_thenSavedEmployee(){
        //Given - Precondition or setup (Refer @BeforeEach for setup)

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
        //Given - Precondition or setup (Refer @BeforeEach for setup)

        Employee employee1 = Employee.builder()
                .firstName("Abhi")
                .lastName("Abhi")
                .email("abhi@gmail.com")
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
        //Given - Precondition or setup (Refer @BeforeEach for setup)
        employeeRepository.save(employee);
        //when
        Employee actualEmployee = employeeRepository.findById(employee.getId()).get();
        //then
        assertThat(actualEmployee.getId()).isEqualTo(employee.getId());
        assertThat(actualEmployee.getFirstName()).isEqualTo("Ram");
        //-----------Equivalent code for Assert library (optional - choose any one library)
        assertEquals(employee.getFirstName(),actualEmployee.getFirstName());
        assertEquals(employee.getId(), actualEmployee.getId());
    }

    //Junit test for FindByEmail operation
    @DisplayName("Junit test for FindByEmail operation")
    @Test
    public void givenEmployeeEmail_whenFindByEmail_thenReturnEmployeeObject(){
        //Given - Precondition or setup (Refer @BeforeEach for setup)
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
        //Given - Precondition or setup (Refer @BeforeEach for setup)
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
        //Given - Precondition or setup (Refer @BeforeEach for setup)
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
        //Given - Precondition or setup (Refer @BeforeEach for setup)
        employeeRepository.save(employee);
        String firstname = "Ram";
        String lastname = "Ram";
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
        //Given - Precondition or setup (Refer @BeforeEach for setup)
        employeeRepository.save(employee);

        //when
        Employee employeeFromDB = employeeRepository.findByJPQLNamedParam(employee.getFirstName(), employee.getLastName());
        //then
        assertThat(employeeFromDB).isNotNull();
        assertThat(employeeFromDB.getFirstName()).isEqualTo(employee.getFirstName());
        assertThat(employeeFromDB.getLastName()).isEqualTo(employee.getLastName());
    }

    //Junit test for custom query using NativeSQL with index params
    @DisplayName("Junit test for custom query using NativeSQL with index params")
    @Test
    public void givenFirstNameAndLastName_whenFindByNativeSQLIndexParams_thenReturnEmployee() {
        //Given - Precondition or setup (Refer @BeforeEach for setup)
        employeeRepository.save(employee);

        //when
        Employee employeeFromDB = employeeRepository.findByNativeSQL(employee.getFirstName(), employee.getLastName());
        //then
        assertThat(employeeFromDB).isNotNull();
        assertThat(employeeFromDB.getFirstName()).isEqualTo(employee.getFirstName());
        assertThat(employeeFromDB.getLastName()).isEqualTo(employee.getLastName());
    }

    //Junit test for custom query using NativeSQL with named params
    @DisplayName("Junit test for custom query using NativeSQL with named params")
    @Test
    public void givenFirstNameAndLastName_whenFindByNativeSQLNamedParams_thenReturnEmployee() {
        //Given - Precondition or setup (Refer @BeforeEach for setup)
        employeeRepository.save(employee);

        //when
        Employee employeeFromDB = employeeRepository.findByNativeSQLNamedParam(employee.getFirstName(), employee.getLastName());
        //then
        assertThat(employeeFromDB).isNotNull();
        assertThat(employeeFromDB.getFirstName()).isEqualTo(employee.getFirstName());
        assertThat(employeeFromDB.getLastName()).isEqualTo(employee.getLastName());
    }
}