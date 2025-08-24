package com.javaguides.suite;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

@Suite
//@SelectClasses({ClassATest.class, ClassBTest.class,ClassCTest.class}) // to select classes to run test case
//@SelectPackages("com.javaguides.annotations") // to select all class from particular package.
@SelectPackages({"com.javaguides.annotations","com.javaguides.suite"})// to select multiple packages
public class TestSuite {

}
