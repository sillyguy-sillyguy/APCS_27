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
		System.out.println("Enter a word.");
		String word = sc.nextLine();
		int length = word.length();
		System.out.println("Letter by Letter:");
		for(int i = 0; i < length; i++){
			System.out.println(word.substring(i, i + 1));
		}
	}
}
