/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.class_relationships_and_interfaces_assignment;

/**
 *
 * @author CGizaw2026
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//Driver class to run the program
public class Class_Relationships_and_Interfaces_Assignment {

    //Main method to create, sort, and display tasks
    public static void main(String[] args) {

        //Create a list to store tasks
        List<Task> tasks = new ArrayList<>();

        //Instantiate Task objects
        tasks.add(new Task("Take out trash", 2, 1));
        tasks.add(new Task("Finish homework", 1, 4));
        tasks.add(new Task("Wash dishes", 2, 2));
        tasks.add(new Task("Fix car", 1, 5));
        tasks.add(new Task("Walk the dog", 3, 1));

        //Sort the tasks by priority then complexity
        Collections.sort(tasks);

        //Print the sorted tasks
        for (Task t : tasks) 
            System.out.println(t);
    }
}

//Interface defining priority methods
interface Priority {
    void setPriority(int priority);
    int getPriority();
}

//Interface defining complexity methods
interface Complexity {
    void setComplexity(int complexity);
    int getComplexity();
}

//Task class implementing Priority, Complexity, and Comparable
class Task implements Priority, Complexity, Comparable<Task> {

    private String name;
    private int priority;
    private int complexity;

    //Constructor to initialize name, priority, and complexity
    public Task(String name, int priority, int complexity) {
        this.name = name;
        this.priority = priority;
        this.complexity = complexity;
    }

    //Priority methods
    public void setPriority(int priority) { this.priority = priority; }
    public int getPriority() { return priority; }

    //Complexity methods
    public void setComplexity(int complexity) { this.complexity = complexity; }
    public int getComplexity() { return complexity; }

    //Compare tasks first by priority, then by complexity
    @Override
    public int compareTo(Task other) {
        if (this.priority != other.priority) 
            return Integer.compare(this.priority, other.priority);
        return Integer.compare(this.complexity, other.complexity);
    }

    //Return task information as a string
    public String toString() {
        return name + " | Priority: " + priority + " | Complexity: " + complexity;
    }
}
