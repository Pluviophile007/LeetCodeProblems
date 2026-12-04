package com.leetcode.problems.topic.epam.question;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmployeesInformation {
    record Employee(String name, String dept, double salary) {}

    static List<Employee> emps = List.of(
            new Employee("A", "Eng", 150_000),
            new Employee("B", "Eng", 170_000),
            new Employee("C", "Sales", 95_000),
            new Employee("D", "Sales", 110_000)
    );

    public static void main(String[] args) {
        var map = emps.stream().
                collect(Collectors.groupingBy(Employee::dept, Collectors.maxBy(Comparator.comparing(Employee::salary))));
        System.out.println(map);
    }
}
