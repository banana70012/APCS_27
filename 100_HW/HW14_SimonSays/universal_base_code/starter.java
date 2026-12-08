/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.*;
import pkg.*;

class starter {
	public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a difficulty level: 1, 2, or 3");
        int diff = sc.nextInt();
        sc.nextLine();
        String ans = "";
        boolean lost = false;
        /* 
            Basics of the game:
            - Given a set of words, the player must memorize the colors
            - After a 5 second delay, the player must type in each color one at a time on separate lines
            - At any point, if they type in an incorrect color, the game ends. The game will print out the correct colors.
            - If they get them all right, the game will continue and add one more word to the series.
            - The series changes every round.
        */

        //  Given the Colors class, use the following method calls to help this program.
        Colors.print("Test 1");         // This prints out the value given without a new line   
        Colors.println("Test 2");       // This prints out the value given then a new line
        Colors.print("Test 3", "BRIGHT_Red");       // 2 String parameters: Value, Color of text
        Colors.println("Test 4", "BRIGHT_Red");     // 2 String parameters: Value, Color of text WITH a new line after
        Colors.print("Test 5", "BRIGHT_Red", "BG_Blue");         // 3 String parameters: Value, Color of text, Color of background
        Colors.println("Test 6", "BRIGHT_Red", "BG_Blue");       // 3 String parameters: Value, Color of text, Color of background WITH a new line after
        // Notice: for the colors, you must concatenate "BRIGHT_" or "BG_" to the input parameter to get the bright or background versions of the colors.

        // Feel free to comment out the test code above when you start your assignment

        if(diff == 1){
            int cheeseburger = 1;
            String[] listman = new String[1000000];
            while(!lost){
                listman[cheeseburger-1] = getColorWord();
                System.out.println("Round "+cheeseburger);
                System.out.println("Please memorize the following:");
                for(int i = 0; i <cheeseburger; i++){
                    System.out.println(listman[i]);
                }
                delay(5);
                Colors.println();
                Colors.println();
                Colors.println();
                Colors.println();
                Colors.println();
                Colors.println();
                Colors.println();
                System.out.println("Type in the colors one at a time!");
                for(int i = 0; i < cheeseburger; i++){
                    String cheese = sc.nextLine();
                    if(!cheese.equalsIgnoreCase(listman[i])){
                        System.out.println("You lost!");
                        System.out.println("The correct colors were:");

                        for(int e = 0; e <cheeseburger; e++){
                        System.out.println(listman[e]);
                        }
                        lost = true;
                        break;
                        
                }
                }
                cheeseburger++;
                
            }
        }
        else if(diff == 2){
            String cheese;
            int cheeseburger = 1;
            String[] listman = new String[1000000];
            String[] listman_color = new String[1000000];
            int randomdude = 0;
            while(!lost){
                listman[cheeseburger-1] = getColorWord();
                listman_color[cheeseburger-1] = getColorWord();
                System.out.println("Round "+cheeseburger);
                System.out.println("Please memorize the following:");
                for(int i = 0; i <cheeseburger; i++){
                    Colors.println(listman[i],listman_color[i]);
                }
                delay(5);
                Colors.println();
                Colors.println();
                Colors.println();
                Colors.println();
                Colors.println();
                Colors.println();
                Colors.println();
                System.out.println("Type in the colors one at a time!");
                for(int i = 0; i < cheeseburger; i++){
                    randomdude = (int)(Math.random()*2);
                    if(randomdude == 0){
                    System.out.println("Please input the color of the word!");
                    cheese = sc.nextLine();
                    if(!cheese.equalsIgnoreCase(listman_color[i])){
                        System.out.println("You lost!");
                        System.out.println("The correct words were:");
                        for(int e = 0; e <cheeseburger; e++){
                        Colors.println(listman[e],listman_color[e]);
                        }
                        lost = true;
                        break;
                        
                }
            }
                if(randomdude == 1){
                    System.out.println("Please input the word! ");
                    cheese = sc.nextLine();
                    if(!cheese.equalsIgnoreCase(listman[i])){
                        System.out.println("You lost!");
                        System.out.println("The correct words were:");
                        for(int e = 0; e <cheeseburger; e++){
                        Colors.println(listman[e],listman_color[e]);
                        }
                        lost = true;
                        break;
                        
                }
                }
                
                
            }
            cheeseburger++;
        }
    }
        else if(diff == 3){
            String cheese;
            int cheeseburger = 1;
            String[] listman = new String[1000000];
            String[] listman_color = new String[1000000];
            String[] listman_highlight = new String[1000000];
            int randomdude = 0;
            while(!lost){
                listman[cheeseburger-1] = getColorWord();
                listman_color[cheeseburger-1] = getColorWord();
                listman_highlight[cheeseburger-1] = getColorWord();
                System.out.println("Round "+cheeseburger);
                System.out.println("Please memorize the following:");
                for(int i = 0; i <cheeseburger; i++){
                    Colors.println(listman[i],listman_color[i],listman_highlight[i]);
                }
                delay(5);
                Colors.println();
                Colors.println();
                Colors.println();
                Colors.println();
                Colors.println();
                Colors.println();
                Colors.println();
                System.out.println("Type in the colors one at a time!");
                for(int i = 0; i < cheeseburger; i++){
                    randomdude = (int)(Math.random()*3);
                    if(randomdude == 0){
                    System.out.println("Please input the color of the word!");
                    cheese = sc.nextLine();
                    if(!cheese.equalsIgnoreCase(listman_color[i])){
                        System.out.println("You lost!");
                        System.out.println("The correct words were:");
                        for(int e = 0; e <cheeseburger; e++){
                        Colors.println(listman[e],listman_color[e],listman_highlight[e]);
                        }
                        lost = true;
                        break;
                        
                }
            }
                if(randomdude == 1){
                    System.out.println("Please input the word! ");
                    cheese = sc.nextLine();
                    if(!cheese.equalsIgnoreCase(listman[i])){
                        System.out.println("You lost!");
                        System.out.println("The correct words were:");
                        for(int e = 0; e <cheeseburger; e++){
                        Colors.println(listman[e],listman_color[e],listman_highlight[e]);
                        }
                        lost = true;
                        break;
                        
                }
                }
                if(randomdude == 2){
                    System.out.println("Please input the highlight!");
                    cheese = sc.nextLine();
                    if(!cheese.equalsIgnoreCase(listman_highlight[i])){
                        System.out.println("You lost!");
                        System.out.println("The correct words were:");
                        for(int e = 0; e <cheeseburger; e++){
                        Colors.println(listman[e],listman_color[e],listman_highlight[e]);
                        }
                        lost = true;
                        break;
                        
                }
                }
                
                
            }
            cheeseburger++;
        }
            
            
            /*
                Difficulty level 3:
                    This should act the same as difficulty level 2 with the following changes:
                    The user will receive a series of colors as words, as text color, and as background color (ex. "Red", "Blue", "Green", etc.)
                    The computer will randomly choose either to check the word as text, as a color, or as background color
                    The user must type in the colors in the correct order
                    All of the text words, the text colors and the background colors should be stored to be checked later
            */
        

        }
        else {
            System.out.println("Wrong number, try again.");
        }
    }

    // This method should take in a String array as a parameter and print out each element in the array.
    public static void printArray(String[] arr){
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
	}


    // This method can be called to return a random color. This syntax is the correct syntax for the Colors class. 
    public static String getColorWord(){
        int rand = (int)(Math.random()*5);
        switch (rand){
            case 0: return "Purple";
            case 1: return "Red";
            case 2: return "Green";
            case 3: return "Yellow";
            case 4: return "Blue";
            default: return "White";
        }
    }

    // This method can be called to delay for a certain number of seconds.
    // The parameter count represents the number of seconds to delay.
    public static void delay(int count){
        for (int i = 0; i < count; i++) {
			System.out.print(count-i);
			try{
				Thread.sleep(1000);
			}
			catch(InterruptedException e){
				e.printStackTrace();
			}
        }
    }
}
