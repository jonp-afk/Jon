/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package studentmain;

/**
 *
 * @author jprice2027
 */
//public class
public class StudentMain{
    public static void main(String args[]){
        
        /*I supply a very basic “skeleton code” for a Student Class
Often in jobs in IT you will be given the “high level” Class to work on
You need to make it work properly - add features and so on
I want you to alter this base Class as follows:
Each student object should have 3 courses
Each course will have a test
Provide constructors (overloaded) for student/course objects
Each test score will be initialized to zero
Provide methods to  setTestScore and getTestScore for each course
Provide a method called getAverage that computes this
Alter toString to provide the student details
Modify the driver Class to allow adding students and getting their scores
Provide a planning doc to show your logic in how you design the classes/relationships
Provide a simple UML Class Diagram to show the relationships, and where the public/private methods are*/
        
        //students are added along with their course details
        Course course1 = new Course(73);
        Course course2 = new Course(49);
        Course course3 = new Course(100);
        Student st1 = new Student("Bob", "Smith", course1, course2, course3);
        Course course4 = new Course(99);
        Course course5 = new Course(0);
        Course course6 = new Course(100);
        Student st2 = new Student("Peter", "Smith", course4, course5, course6);
        Course course7 = new Course(26);
        Course course8 = new Course(69);
        Course course9 = new Course(44);
        Student st3 = new Student("Michael", "Bobbins", course7, course8, course9);
        System.out.println(st1);
        System.out.println(st2);
        System.out.println(st3);
    }
}

//basic class Student - should have 3 courses
class Student{
    private String firstName, lastName;
        Course c1 = new Course();
        Course c2 = new Course();
        Course c3 = new Course();

    //empty constructor to create empty Student object
    
    public Student(){
        firstName = "";
        lastName = "";
    }

//basic constructor to create Student object with name only
    public Student(String first, String last){
        firstName = first;
        lastName = last;
    }
//needs a constructor to include 3 course objects
    public Student(String first, String last, Course in1, Course in2, Course in3){
        firstName = first;
        lastName = last;
        c1 = in1;
        c2 = in2;
        c3 = in3;
    }
    

    //average method which uses the getter method to retreive the course objects
    public double getAverage(){
    int score1 = c1.getTestScore();
    int score2 = c2.getTestScore();
    int score3 = c3.getTestScore();
    return (score1 + score2 + score3)/3.0;
    
    
}
    //basic toString code
    public String toString(){
        String result = firstName + " " + lastName + "\n";
        String course1 = "Course 1: " + c1.getTestScore() + "\n";
        String course2 = "Course 2: " + c2.getTestScore() + "\n";
        String course3 = "Course 3: " + c3.getTestScore() + "\n";
        String average = "Average: " + getAverage() + "\n";
        return result + course1 + course2 + course3 + average;
    }
}

//basic class Course
class Course{
private int score = 0;

//initializes all scores at zero
public Course(){ 
    score = 0;
}

//defining a course by its score
public Course(int inScore){
    score = inScore;
}

//getters and setters
public int setTestScore(int inScore){
score = inScore;
return score;
}


public int getTestScore(){
return score;
}

}
