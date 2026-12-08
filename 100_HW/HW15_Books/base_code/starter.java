/*
 *	Author: AJ Conroy
 *  Date: 12/3/26
*/

import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws FileNotFoundException {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter the file name of one of the text files in the \'books\' folder: (Ex: test.txt)");
		String textFile = sc.nextLine();		// This is one of the files in the 'books' folder. It MUST exist.
		String[] arr = fillArray(textFile);		// Uses the fillArray method that has been built below. This fills the array 'arr' with each word individually in the text file.
		System.out.println();


		/*
			The only time you should use Scanner with (System.in) is within the 'main' method.
			At no point should any other method use Scanner(System.in)
		*/
		while(true){
			System.out.println("What action would you like to take?");
			System.out.println("1. Check text file (file)");
			System.out.println("2. Print the text given (print)");
			System.out.println("3. Print the text backwards (printBack)");
			System.out.println("4. Print a certain number of words (printNum)");
			System.out.println("5. Change the text file (change)");
			System.out.println("6. Check the number of words in a text (check)");
			System.out.println("7. Most common word (common)");
			String choice = sc.nextLine();
			System.out.println();
			if(choice.equalsIgnoreCase("file")){
				System.out.println(textFile);
			}			
			else if(choice.equalsIgnoreCase("print")){
				printsArray(arr);
			}
			else if(choice.equalsIgnoreCase("printback")){
				printsArrayBack(arr);
			}
			else if(choice.equalsIgnoreCase("printnum")){
				System.out.println("Please input a number!");
				int choicenew1 = sc.nextInt();
				sc.nextLine();
				printsNumber(arr, choicenew1);
			}
			else if(choice.equalsIgnoreCase("change")){
				System.out.println("What is the file name?");
				textFile = sc.nextLine();
			}
			else if(choice.equalsIgnoreCase("check")){
				System.out.println("What would you like to check for?");
				String textFilee = sc.nextLine();
				System.out.println("That word appears "+checksArray(arr, textFilee)+" times");
			}
			else if(choice.equalsIgnoreCase("common")){
			System.out.println("The most common word is "+mostCommon(arr));
			}
			else{
				System.out.println("You typed it in wrong dummy!");
			}
			System.out.println("----------");
		}
	}


	/* ---------------------------------------------------------------------------------------
		The printsArray method prints the entire array given.
	*/
	public static void printsArray(String[] arr){
		for(int john_porks_favorite_step_cousin_paul_dork = 0; john_porks_favorite_step_cousin_paul_dork < arr.length; john_porks_favorite_step_cousin_paul_dork++){
			System.out.print(arr[john_porks_favorite_step_cousin_paul_dork]+" ");
		}
	}


	/* ---------------------------------------------------------------------------------------
		The printsArrayBack method prints the entire array given in opposite order.
	*/
	public static void printsArrayBack(String[] arr){
		
		for(int john_porks_favorite_friend_bob_lorck = arr.length - 1; john_porks_favorite_friend_bob_lorck >= 0; john_porks_favorite_friend_bob_lorck--){
			System.out.print(arr[john_porks_favorite_friend_bob_lorck]+" ");
		}
	}


	/* ---------------------------------------------------------------------------------------
		The printsNumber method prints "num" words out of the entire given array.
		If the number is larger than the number of words in the array, it tells the user too large and to try again.
			This should immediately end the method.
	*/
	public static void printsNumber(String[] arr, int num){
		if(arr.length < num){
		System.out.println("Nice try! John Pork, Bob Lorck, and Paul Dork are angry at you!");
		}
		else{
			for(int john_porks_favorite_step_cousins_brother_daniel_smork = 0; john_porks_favorite_step_cousins_brother_daniel_smork < num; john_porks_favorite_step_cousins_brother_daniel_smork++){
				System.out.print(arr[john_porks_favorite_step_cousins_brother_daniel_smork]+" ");
			}
		}
	}


	/* ---------------------------------------------------------------------------------------
		The checksArray method checks the given array for a given String.
		It counts the number of occurences that the given String shows up.
		The count is returned to the call.
	*/
	public static int checksArray(String[] arr, String check){
		int jimmy_dork =0;
		for(int john_porks_favorite_unknown_step_child_jimmy_dork = 0; john_porks_favorite_unknown_step_child_jimmy_dork < arr.length; john_porks_favorite_unknown_step_child_jimmy_dork++){
				if(arr[john_porks_favorite_unknown_step_child_jimmy_dork].equalsIgnoreCase(check)){
					jimmy_dork++;
				}
			}
			return jimmy_dork;
	}


	/* ---------------------------------------------------------------------------------------
		The mostCommon method finds the most common word in the given array.
		It returns the String of the most common word.
		This is a harder method but is doable!
		Do this one last!
	*/
	public static String mostCommon(String[] arr){
		String jp_and_sons = "Yep";
		int jp_and_sons_as_well = 0;
		for(int john_pork_himself = 0; john_pork_himself < arr.length; john_pork_himself++){
			int jimmy_pork = 0;
			for(int john_porks_clone = 0; john_porks_clone < arr.length; john_porks_clone++){
				if(arr[john_pork_himself].equalsIgnoreCase(arr[john_porks_clone])){
					jimmy_pork++;
				}
			}
			if(jimmy_pork > jp_and_sons_as_well){
				jp_and_sons_as_well = jimmy_pork;
				jp_and_sons = arr[john_pork_himself];
			}
		}
		return jp_and_sons;	// Dummy value, delete when needed.
	}




	// ---------------------------------------------------------------------------------------
	/*
		The fillArray method returns an array filled of all of the words in a given text file (String).
		Each word is slotted into its own index in the array.
		The array length is the number of words in the text file.
		A precondition is that "String args" must be a valid .txt file stored in the "books" folder.
	*/
	public static String[] fillArray(String arg) throws FileNotFoundException {
		File text = new File("./books/" + arg);
		Scanner sc = new Scanner(text);
		int lineNumber = 0;
		while(sc.hasNext()){
			sc.next();
			lineNumber++;
		}

		String[] arr = new String[lineNumber];
		sc = new Scanner(text);
		for(int i = 0; i < lineNumber; i++){
			arr[i] = sc.next();
        }
		return arr;
	}

}
