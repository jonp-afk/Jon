/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package radiuscalc;
import java.util.Scanner;
/**
 *
 * @author jprice2027
 */
public class RadiusCalc {

    /**
     * @param args the command line arguments
     */
    //carry out calculations or circular items
    //such as a circle, a sphere, a cone, a column
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("This program calculates round item numbers such as \n" +
                "1 - Area of a circle (pi r^2)\n" +
                "2 - Volume of a sphere (4/3 pi r^3)\n" +
                "3 - Volume of a cone (pi r^2 h/3)\n" +
                "4 - Volume of a column (pi r^2 h)");
        System.out.println("Type the number for which one you want to calculate");
       int i = 0; 
        while (i != 1 && i!= 2 && i!= 3 && i !=4){
            i = s.nextInt();
            if (i == 1){
                cCalc(s);
            }else if (i == 2){
                sCalc(s);
            }else if(i == 3){
                cCalc2(s);
            }else if(i == 4){
                cCalc3(s);
            }
        if (i != 1 && i!= 2 && i!= 3 && i !=4){
            System.out.println("Enter a number between 1 and 4:");
        }
        }
    }
    
    public static void cCalc3(Scanner s){
        System.out.println("enter the radius of your column:");
        double r = Math.abs(s.nextDouble());
        System.out.println("Enter the height of your column:");
        double h = Math.abs(s.nextDouble());
        double result = Math.PI * Math.pow(r, 2) * h;
        System.out.println(result);
    }
    
    public static void cCalc2(Scanner s){
        System.out.println("enter the radius of your cone:");
        double r = Math.abs(s.nextDouble());
        System.out.println("enter the height of your cone:");
        double h = Math.abs(s.nextDouble());
        double result = Math.PI * Math.pow(r, 2) * h * (1.0/3);
        System.out.println(result);
    }
    
    public static void cCalc(Scanner s){
        System.out.println("enter the radius of your circle:");
        double r = Math.abs(s.nextDouble());
        double result = Math.PI * Math.pow(r, 2);
        System.out.println(result);
    }
    
    public static void sCalc(Scanner s){
        System.out.println("enter the radius of your sphere:");
        double r = Math.abs(s.nextDouble());
        double result = (4.0/3) * Math.PI * Math.pow(r, 3);
        System.out.println(result);
    }
}


