/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package interfacesproject;
import java.util.*;
/**
 *
 * @author jprice2027
 */

//methods to set priority to a value and get a priority integer
interface Priority{
    void setPriority(int priorityValue);
    int getPriority();
}

//methods to set complexity to a value and get a complexity integer
interface Complexity{
    void setComplexity(int complexityValue);
    int getComplexity();
}
public class InterfacesProject {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        /*In this project you will set up a to-do list of tasks with different complexities and priorities, and compare these.

Set up an interface called Priority, with methods setPriority and getPriority. This intrrface should allow defining a way to establish numeric priority 
between different object instances.

Design a Class called Task and implement it (instantiate objects) in the main method, that instantiates one or more of these to-do tasks. 
Task should implement Priority.

Have Task also implement the Complexity interface shown earlier (in MiniQuiz). Also have task implement the Comparable Interface 
(it is in the standard Class library, no need to import anything). 

the driver class (containing the main method) should rank the tasks in order of piority, then complexity.

I need you to submit the UML diagram and the code.*/
        
        //creating a new arraylist to store tasks objects and adding them to the list
        ArrayList taskList = new ArrayList();
        Task task1 = new Task("do comp sci", 4, 1);
        Task task2 = new Task("do math hw", 1, 2);
        Task task3 = new Task("study for physics", 2, 5);
        Task task4 = new Task("eat dinner,", 4, 5);
        Task task5 = new Task("study for polisci final", 3, 3);
        taskList.add(task1);
        taskList.add(task2);
        taskList.add(task3);
        taskList.add(task4);
        taskList.add(task5);
        
        //taking advantage of the comparable interface to use collections.sort to arrange the list
        Collections.sort(taskList);
        System.out.println(taskList); //calls toString
        
        
    }
    
}

class Task implements Priority, Complexity, Comparable<Task>{ //Task implements all needed interfaces
    //private variable declaration
    private String name;
    private int priorityValue, complexityValue, priorityCompare, complexityCompare;
    
    //constructor for a basic task containing a name, priority, and complexity
    public Task(String inName, int inPriority, int inComplexity){
        name = inName;
        priorityValue = inPriority;
        complexityValue = inComplexity;
    }
    
    //getters and setters
    public  void setPriority(int newPriority){
         priorityValue = newPriority;
    }
    public int getPriority(){
    return priorityValue;
    }
    
    public void setComplexity(int newComplexity){
        complexityValue = newComplexity;
    }
    
    public int getComplexity(){
        return complexityValue;
    }
   
    //use of the compareTo method that comes with the comparable interface
    public int compareTo(Task otherTask){
        priorityCompare = Integer.compare(this.priorityValue, otherTask.priorityValue); //comparing priorities using this. and other.
        //lower numbers indicate higher placement in the ranking
        
        //if priorities are equal complexity is checked
        if (priorityCompare == 0){
            return Integer.compare(this.complexityValue, otherTask.complexityValue);
        }
        else return priorityCompare;
    }
    //toString to print a task's details
    public String toString(){
        return "Task: " + name + "\nPriority: " + priorityValue + "\nComplexity: " + complexityValue + "\n";
    }
}
