package com.test.AirInfotech;

import org.testng.TestNG;
import java.util.ArrayList;
import java.util.List;

public class Test_Runner {

    public static void main(String[] args) {
        TestNG testng = new TestNG();
        List<String> suites = new ArrayList<>();
        suites.add("file:///D:/Users/Infolap38/Desktop/AirInfotech/testng.xml"); // full path to your testng.xml
        testng.setTestSuites(suites);
        testng.run();
    }
}
