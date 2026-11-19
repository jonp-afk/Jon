/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hangmangame;
import java.awt.*;
import javax.swing.*;
import java.util.*;

/**
 *
 * @author jprice2027
 */

public class HangmanGame{

/**
* @param args the command line arguments
*/
public static void main(String arg[]){
//create a new JFrame object, initialize
JFrame frame = new JFrame("Display Graphics");
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //the code ends when the graphic panel is closed
frame.setSize(400,300);
// Create a new identifier for a Basic JPanel (DisplayGraphics) called "panel",
// then create a new BasicJPanel object for it to refer to.
HangmanGraphic panel = new HangmanGraphic();
//panel object is the content pane of JFrame, which puts it into the drawable area
// we do all our drawing to panel, using paintComponent() in the graphic class
frame.setContentPane(panel);
frame.setVisible(true);

//defining scanner object and declaring variables
Scanner scan = new Scanner(System.in);
int health = 6;
String userReset = "";

ArrayList letters = new ArrayList(); //creating arrayList to track already guessed letters

//user instructions
System.out.println("WELCOME TO HANGMAN");
System.out.println("HOW TO PLAY:");
System.out.println("You have been given a random 7 letter word that you will have to guess by inputting letters.");
System.out.println("When prompted, type a single letter. If it is in the word, the blanks will be filled in appropriately with your letter.");
System.out.println("If your letter is not in the word, your graphic panel will be updated with part of the hangman stick figure.");
System.out.println("Once the figure is fully drawn(after 6 wrong letters) you lose.");
System.out.println("If you fill in all the letters before the figure is fully drawn, you win. Good luck and have fun!");
WordBank word = new WordBank(); //creating new object of the word bank class

//while loop for the whole game, which ends when the user types done
while(!userReset.toLowerCase().equals("done")){ //toLowerCase means that the user input is not case sensitive as it converts to lower case
String gameWord = word.WordPicker(); //selecting random word from word bank class using it's method and storing it in gameWord 

//breaking up the game word into individual letter variables
String letter1 = String.valueOf(gameWord.charAt(0));
String letter2 = String.valueOf(gameWord.charAt(1));
String letter3 = String.valueOf(gameWord.charAt(2));
String letter4 = String.valueOf(gameWord.charAt(3));
String letter5 = String.valueOf(gameWord.charAt(4));
String letter6 = String.valueOf(gameWord.charAt(5));
String letter7 = String.valueOf(gameWord.charAt(6));

//creating blank variables corresponding to each letter
String guessLetter1 = "_";
String guessLetter2 = "_";
String guessLetter3 = "_";
String guessLetter4 = "_";
String guessLetter5 = "_";
String guessLetter6 = "_";
String guessLetter7 = "_";

//this is the main while loop that repeatedly prompts the user for guesses
//Before the user inputs a guess, we have to first check that the game has not ended(letters are still blank or their health is over 0)
while((health > 0) && (guessLetter1.equals("_") || guessLetter2.equals("_") || guessLetter3.equals("_") || guessLetter4.equals("_")
|| guessLetter5.equals("_") || guessLetter6.equals("_") || guessLetter7.equals("_"))){
    
    //printing out the all the letters(blank or filled in) and promting user for a guess with scanner
    System.out.println(guessLetter1 + " " + guessLetter2 + " " + guessLetter3 + " " + guessLetter4 + " " 
    + guessLetter5 + " " + guessLetter6 + " " + guessLetter7);
    System.out.println("Guess a letter: ");
    String userGuess = scan.nextLine();
    
    boolean validGuess = false; //boolean variable to keep track of right and wrong guesses
    
    //once the user makes a guess, we first check if they have entered a single letter. if not, they are given an error message and guess again
    if (userGuess.length() == 1 && Character.isLetter(userGuess.charAt(0))){
        
        //we then ensure that the user has not guessed the letter prior by checking if the letter arraylist contains the letter already.
        if (!letters.contains(userGuess.toLowerCase())){
            
            //once the user's guess passes these checks, their letter is added to the arraylist so they can't guess it again
            letters.add(userGuess.toLowerCase()); //converting to lowercase so the guesses are not case sensitive
    
            //the user's guess is now checked to see if it matches up with each letter in the game word
            if (userGuess.toLowerCase().equals(letter1)) { //converting to lowercase since the game words are in lower case and we check for an exact match
                guessLetter1 = letter1; //replacing the blank symbol with the correct letter
                validGuess = true;                
            }
    
            if (userGuess.toLowerCase().equals(letter2)) {
                guessLetter2 = letter2;
                validGuess = true;
            }
     
            if (userGuess.toLowerCase().equals(letter3)) {
                guessLetter3 = letter3;
                validGuess = true;
            }
     
            if (userGuess.toLowerCase().equals(letter4)) {
                guessLetter4 = letter4;
                validGuess = true;
            }
     
            if (userGuess.toLowerCase().equals(letter5)) {
                guessLetter5 = letter5;
                validGuess = true;
            }
     
            if (userGuess.toLowerCase().equals(letter6)) {
                guessLetter6 = letter6;
                validGuess = true;
            }
     
            if (userGuess.toLowerCase().equals(letter7)) {
                guessLetter7 = letter7;
                validGuess = true;
            }
            
            //if the letter is anywhere in the game word the system tells them they are correct
            if(validGuess == true){
                System.out.println("Correct!");
            }
    
            //if the boolean variable is still false(wrong guess) they are told they are incorrect. 
            if(validGuess == false){
                System.out.println("Incorrect. Check your graphics panel.");
                health--; //health is deducted by 1
                panel.setHealth(health); //sets the health variable in the graphic class to the user's health, which will redraw the graphic               
            }
        
        }
        
        else{
            System.out.println("Letter already guessed. Try again."); //warning if the user guessed the letter already
        }

    } 
    
    else{
        System.out.println("Invalid entry. Guess only a single letter."); //warning if they entered something that is not a single letter
    } 
}

//Once the loop has ended this means the user has won or lost. We then check which condition they met and reveal the word.
if (health > 0){
    System.out.println("You won! The word was " + gameWord); //win message
}

else{
    System.out.println("You lost. The word was " + gameWord); //loss message
}
       
//regardless of win or loss we give the user the option to play again or quit by typing done
System.out.println("Thank you for playing! If you want to finish, type \"done\". If you want to play again, press enter or type anything else.");
userReset = scan.nextLine();

//clearing the guessed letter array list, resetting health back to full, and resetting the graphic panel for the next game
letters.clear();
health = 6;
panel.setHealth(health);
}

frame.dispose(); //closes graphic window so the program can end once the user is finished
}
}

//second class for graphics
class HangmanGraphic extends JPanel{
//this is a constructor method.
public HangmanGraphic(){
super();
}

//private variable for health and its setter method so the panel can be updated based on the game in the main method
private int health = 6;
public void setHealth(int inHealth){
        health = inHealth;
        repaint(); //tells the panel to redraw
    }


//private variables to specify locations on the graphic panel and make a new brown color
private final Color BROWN = new Color(139, 69, 19);
private final int MID = 150;
private final int TOP = 50;

//Paint component method that is called automatically when the panel needs to be redrawn. This is where the graphic is drawn.
public void paintComponent(Graphics g){
super.paintComponent(g); //clears graphic     
g.setColor(Color.lightGray); //set the graphics object's paint color for next action
g.fillRect(0, 175, 300, 50); // ground
g.setColor(Color.yellow); //restting paint color
g.fillOval(-40, -40, 80, 80); // sun
g.setColor(BROWN);
g.drawLine(MID-65, TOP+110, MID-85, TOP+125); // left base
g.drawLine(MID-65, TOP+110, MID-45, TOP+125); // right base
g.drawLine(MID-65, TOP+110, MID-65, TOP-30); // pole
//pieces of the gallow that connect to the man
g.drawLine(MID-65, TOP-30, MID, TOP-30);
g.drawLine(MID, TOP-30, MID, TOP);
g.setColor(Color.BLACK); //resetting paint color to black for the drawing of the hangman

//series of if statements that draw different parts of the man as health decreases
//we use <=5 so that when health is lower then 5 and the panel is redrawn it doesn't delete previously drawn parts of the man
if (health <= 5){
    g.drawOval(MID-20, TOP, 40, 40);// head
    g.fillOval(MID-10, TOP+10, 5, 5); // left eye
    g.fillOval(MID+5, TOP+10, 5, 5);// right eye
    g.drawArc(MID-10, TOP+20, 20, 10, 190, 160); // smile
}

if (health <= 4){
    g.drawLine(MID, TOP+40, MID, TOP+90); // neck
}

if (health <= 3){
g.drawLine(MID, TOP+60, MID-25, TOP+70); // left arm
}
if (health <= 2){
g.drawLine(MID, TOP+60, MID+25, TOP+70); // right arm
}

if (health <= 1){
g.drawLine(MID, TOP+90, MID-20, TOP+100); // left leg
}

if (health == 0){
g.drawLine(MID, TOP+90, MID+20, TOP+100); // right leg
}

}


}


//third class to select a random word for the game
class WordBank{
    ArrayList<String> words = new ArrayList<String>(); //creating arraylist for words
    private int wordGenerator; //private variable to be used to determine the word for the game
    //constructor that defines the arraylist that makes up the class with 31 seven letter words
    public WordBank(){
        words.add("amazing");
        words.add("another");
        words.add("because");
        words.add("between");
        words.add("brother");
        words.add("country");
        words.add("curious");
        words.add("dancing");
        words.add("evening");
        words.add("example");
        words.add("family");
        words.add("freedom");
        words.add("friends");
        words.add("general");
        words.add("holiday");
        words.add("hangman");
        words.add("imagine");
        words.add("journey");
        words.add("kitchen");
        words.add("morning");
        words.add("nothing");
        words.add("picture");
        words.add("problem");
        words.add("reading");
        words.add("science");
        words.add("student");
        words.add("teacher");
        words.add("thought");
        words.add("welcome");
        words.add("weather");
        words.add("without");
    }
    
    //method to select a random word. We use a random integer generator based on the size of the arraylist
    public String WordPicker(){
        Random rand = new Random();
        wordGenerator = rand.nextInt(words.size()); //stores the number in wordGenerator variable
        return words.get(wordGenerator); 
        //the corresponding word in the arraylist for the index we generated is selected and returned when this method is called
        //thus we get our word for the game
    }
}