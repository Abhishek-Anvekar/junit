package com.javaguides.spring_boot_testing.repository;

import com.javaguides.spring_boot_testing.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

//no need to add @Repository annotation because SimpleJpaRepository class implement JpaRepository.
//SimpleJpaRepository has @Repository annotation so it is not required to annotate here
public interface EmployeeRepository extends JpaRepository<Employee,Long> {

    Optional<Employee> findByEmail(String email);

    //Define custom query using JPQL with index params
    @Query("select e from Employee e where e.firstName = ?1 and e.lastName = ?2")
    Employee findByJPQL(String firstName, String lastName);

    //Define custom query using JPQL with named params
    @Query("select e from Employee e where e.firstName =:firstName and e.lastName =:lastName")
    Employee findByJPQLNamedParam(@Param("firstName") String firstName, @Param("lastName") String lastName);

    //Define custom query using NativeSQL with index params
    @Query(value = "select * from employee e where e.first_name = ?1 and e.last_name = ?2",nativeQuery = true)
    Employee findByNativeSQL(String firstName, String lastName);

    //Define custom query using NativeSQL with Named params
    @Query(value = "select * from employee e where e.first_name =:firstName and e.last_name =:lastName",nativeQuery = true)
    Employee findByNativeSQLNamedParam(@Param("firstName") String firstName, @Param("lastName") String lastName);
}
