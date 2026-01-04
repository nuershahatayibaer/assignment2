import models.Employee;
import models.Person;
import models.Student;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class MyApplication {
    public static void main(String[] args) {
        ArrayList<Person> listPerson = new ArrayList<>();
        ArrayList<Scanner> sc = new ArrayList<>();
        sc.add(new Scanner("/Users/aibar/IdeaProjects/assignment2/src/employees"));
        sc.add(new Scanner("/Users/aibar/IdeaProjects/assignment2/src/students"));

        while(sc.getFirst().hasNext()) {
            listPerson.add(new Employee(sc.getFirst().next(), sc.getFirst().next(), sc.getFirst().next(), sc.getFirst().nextDouble()));
        }
        while(sc.getLast().hasNext()) {
            listPerson.add(new Student(sc.getLast().next(), sc.getLast().next(), sc.getLast().nextDouble()));
        }



        Collections.sort(listPerson);

        printData(listPerson);
    }
    public static void printData(Iterable<Person> personList){
        for(Person person : personList){
            System.out.println(person);
        }
    }
}