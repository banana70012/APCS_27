/*
 *	Author:  AJ Conroy
 *  Date: 12/3/26
*/


import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner john_pork = new Scanner(System.in);
		System.out.println("Please input a first and last name separated by a space!");
		String john_porks_cousin_john_ham = john_pork.nextLine();
		if(john_porks_cousin_john_ham.indexOf(" ") == -1){
			System.out.println("WHERE IS THE SPACE!!!!????? You make John Pork and John Ham unhappy!");
		}
		else{
			System.out.println("The last name is "+john_porks_cousin_john_ham.substring(john_porks_cousin_john_ham.indexOf(" ")+1));
		}

		
	}
}
