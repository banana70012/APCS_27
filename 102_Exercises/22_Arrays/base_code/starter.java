/*
 *	Author:AJ Conroy
 *  Date:11/9/26
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		 int [] cheeseburgerandfrieswithamilkshake = new int[1001];
		 cheeseburgerandfrieswithamilkshake[0] = 3;
		 int [] _55burgers55fries55tacos55pies55cokes100tatertots100pizzas100tenders100meatballs = new int[1001];
		 _55burgers55fries55tacos55pies55cokes100tatertots100pizzas100tenders100meatballs[0] = 1000;
		 int count =1;
		 while(count<=1000){
			cheeseburgerandfrieswithamilkshake[count] = cheeseburgerandfrieswithamilkshake[(count-1)] + 3;
			count++;
		 }
		 count =1;
		 while(count<=1000){
			cheeseburgerandfrieswithamilkshake[count] = cheeseburgerandfrieswithamilkshake[(count-1)] - 1;
			count++;
		 }
		 count = 0;
		 while(count<=1000){
			System.out.println("first array: "+cheeseburgerandfrieswithamilkshake[count]);
			System.out.println("second array: "+_55burgers55fries55tacos55pies55cokes100tatertots100pizzas100tenders100meatballs[count]);
			count++;
		 }
	}
}
