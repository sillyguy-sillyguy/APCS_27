/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a first name and last name with a space in the middle.");
		String name = sc.nextLine();
		int space = name.indexOf(" ");
		if(space==-1){
			System.out.println("You did not enter a space.");
		}
		else{
			System.out.println("The last name is: " + name.substring(space + 1));
		}
	}
}
