package se.sprinto.hakan.demo;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Address address = new Address("Gatan 10", "18130");

        List<Child> childList = new ArrayList<>();
        Child child = new Child("Kalle Gleissman");
        childList.add(child);

        Person person = new Person("Håkan Gleissman", 54, address, childList);

        System.out.println(person.getName());

        Address address1 = person.getAddress();
        System.out.println(address1.getStreet());

        System.out.println(person.getAddress().getStreet());
    }
}
