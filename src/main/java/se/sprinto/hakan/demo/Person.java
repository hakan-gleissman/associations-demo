package se.sprinto.hakan.demo;

import java.util.List;

public class Person {
    private String name;
    private int age;
    private Address address;
    private List<Child> children;

    public Person(String name, int age, Address address, List<Child> children) {
        this.name = name;
        this.age = age;
        this.address = address;
        this.children = children;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Address getAddress() {
        return address;
    }
}
