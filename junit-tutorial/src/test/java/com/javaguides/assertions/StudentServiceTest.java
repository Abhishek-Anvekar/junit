package com.javaguides.assertions;

import com.javaguides.Student;
import com.javaguides.StudentNotFoundException;
import com.javaguides.StudentService;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {

    @Test
    public void getStudentTest(){
        StudentService studentService = new StudentService();
        Student student = new Student(1,"Abhi");
        List<Student> students = studentService.getStudents();
//        students.add(student);

        boolean actualResult = students.isEmpty();
        //assertTrue(actualResult);
        //assertTrue(()->actualResult);
        //assertTrue(actualResult, "List is Empty");
        //assertTrue(()->actualResult, "List of student is empty");
        //assertTrue(actualResult, ()->"List of student is empty");
        assertTrue(()-> actualResult, ()-> "List of student is empty");

    }

    @Test
    public void getStudentsTestUsingAssertFalse(){
        StudentService studentService = new StudentService();
//        Student student = new Student(1,"Abhi");
        List<Student> students = studentService.getStudents();
//        students.add(student);
        boolean actualResult = students.isEmpty();
//        assertFalse(actualResult);
//        assertFalse(actualResult,"Student list should not be empty");
//        assertFalse(()-> actualResult,"Student list should not be empty");
//        assertFalse(actualResult,()-> "Student list should not be empty");
        assertFalse(()-> actualResult);
    }

    @Test
    public void getStudentByIdTestUsingAssertNull(){
        Student student = new Student(1,"ram");
        StudentService studentService = new StudentService();
        studentService.addStudent(student);

        Student actualObject = studentService.getStudentById(1);

//        assertNull(actualObject);
        assertNull(actualObject,"actualObject is not null");
    }

    @Test
    public void getStudentByIdTestUsingAssertNotNull(){
        Student student = new Student(1,"ram");
        StudentService studentService = new StudentService();
        studentService.addStudent(student);

        Student actualObject = studentService.getStudentById(2);

//        assertNotNull(actualObject);
        assertNotNull(actualObject,"actualObject is null");
    }

    @Test
    public void getStudentByIdTestUsingAssertEquals(){
        Student student = new Student(1,"raaaj");
        StudentService studentService = new StudentService();
        studentService.addStudent(student);
        Student actualStudent = studentService.getStudentById(1);

        assertEquals(1,actualStudent.getId());
//        assertEquals("ram",actualStudent.getName());
        assertEquals(student,actualStudent);
        assertEquals("ram",actualStudent.getName(),"names are not equal");
    }

    @Test
    public void getStudentByIdTestUsingAssertNotEquals(){
        Student student =new Student(1,"ram");
        Student student2 =new Student(1,"ram");

        StudentService studentService = new StudentService();
        studentService.addStudent(student);
        Student actualStudent = studentService.getStudentById(1);

        assertNotEquals(2,actualStudent.getId());
        assertNotEquals(student2,actualStudent);
        assertNotEquals(1,actualStudent.getId(),"Id are equal");
    }

    @Test
    public void getStudentNamesByDepartmentTestUsingAssertArrayEquals(){
        StudentService studentService = new StudentService();
        Student student = new Student(1,"Ram","Mech");
        Student student2 = new Student(2,"varun","IT");
        Student student3 = new Student(3,"pravin","Mech");

        studentService.addStudent(student);
        studentService.addStudent(student2);
        studentService.addStudent(student3);

        String[] actualArray = studentService.getStudentNamesByDepartment("Mech");
        String[] expectedArray = {"Ram","pravin","raj"}; // remove raj to pass the test

//        assertArrayEquals(expectedArray,actualArray);
//        assertArrayEquals(expectedArray,actualArray,"Names are not equal");

        Integer[] actualStudentIds = studentService.getStudentIdsByDepartment("Mech");
        Integer[] expectedStudentIds = {1,3,4}; //remove 4 to pass the test

//        assertArrayEquals(expectedStudentIds,actualStudentIds);
        assertArrayEquals(expectedStudentIds,actualStudentIds,"Ids are not equal");
    }

    @Test
    public void getStudentNamesListByDepartmentTestUsingAssertIterableEquals(){
        StudentService studentService = new StudentService();
        Student student = new Student(1,"Ram","Mech");
        Student student2 = new Student(2,"varun","IT");
        Student student3 = new Student(3,"pravin","Mech");

        studentService.addStudent(student);
        studentService.addStudent(student2);
        studentService.addStudent(student3);

        List<String> actualNameList = studentService.getStudentNamesListByDepartment("Mech");
        List<String> expectedNameList = Arrays.asList("Ram","pravin","raj");// remove raj to pass the test

//        assertIterableEquals(expectedNameList,actualNameList);
//        assertIterableEquals(expectedNameList,actualNameList,"names are not equal");

        List<Integer> actualIdsList = studentService.getStudentIdsListByDepartment("Mech");
        List<Integer> expectedIdsList = Arrays.asList(1,3,4);

        assertIterableEquals(expectedIdsList,actualIdsList,"Ids are not equal");

    }

    @Test
    public void getStudentByNameTestUsingAssertThrow(){
        StudentService studentService = new StudentService();
        Student student = new Student(1,"ram");
        studentService.addStudent(student);

        Student actualStudent = studentService.getStudentByName("ram");

//        assertThrows(StudentNotFoundException.class,()->{
//            studentService.getStudentByName("ram"); //StudentNotFoundException to be thrown but not thrown because student is exist. so test will fail
//        });

//        assertThrows(StudentNotFoundException.class,()->{
//            studentService.getStudentByName("ram"); //StudentNotFoundException to be thrown but not thrown because student is exist. so test will fail
//        },"StudentNotFoundException should be thrown. but, it wasn't");

        assertThrows(RuntimeException.class,()->{
            studentService.getStudentByName("pravin"); //test will pass because RuntimeException is parent of StudentNotFoundException.
        },"StudentNotFoundException should be thrown. but, it wasn't");
    }

    @Test
    public void getStudentByNameTestUsingAssertThrowExactly(){
        StudentService studentService = new StudentService();
        Student student = new Student(1,"ram");
        studentService.addStudent(student);

        Student actualStudent = studentService.getStudentByName("ram");

//        assertThrowsExactly(StudentNotFoundException.class,()->{
//            studentService.getStudentByName("pravin");// assertThrowsExactly expecting exactly StudentNotFoundException and getStudentByName() thrown same exception so test will pass.
//        });

//        assertThrowsExactly(StudentNotFoundException.class,()->{
//            studentService.getStudentByName("ram"); //StudentNotFoundException to be thrown but not thrown because student is exist. so test will fail
//        },"StudentNotFoundException should be thrown. but, it wasn't");

//        assertThrowsExactly(RuntimeException.class,()->{
//            studentService.getStudentByName("pravin"); //test will fail because it's expecting exactly RuntimeException but getStudentByName() thrown StudentNotFoundException.
//        },"StudentNotFoundException should be thrown. but, it wasn't");

//        assertThrowsExactly(NullPointerException.class,()->{
//            studentService.getStudentByName("pravin"); //test will fail because it's expecting exactly NullPointerException but getStudentByName() thrown StudentNotFoundException.
//        },"StudentNotFoundException should be thrown. but, it wasn't");

        StudentNotFoundException exception = assertThrowsExactly(StudentNotFoundException.class, () -> {
            studentService.getStudentByName("pravin");
        }, "StudentNotFoundException should be thrown. but, it wasn't");

//        assertEquals("student not found with name "+student.getName(),exception.getMessage()); // student name will be ram here so it will fail
        assertEquals("student not found with name "+"pravin",exception.getMessage());

    }

}