/*
 *	Author:
 *  Date:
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
			if(choice.equals("file")){
				System.out.println("The text file is: " + textFile);
			}
			else if(choice.equals("print")){
				printsArray(arr);
			}
			else if(choice.equals("printBack")){
				printsArrayBack(arr);
			}
			else if(choice.equals("printNum")){
				System.out.println("How many words of the text would you like to print?");
				int num = sc.nextInt();
				sc.nextLine();
				printsNumber(arr, num);
			}
			else if(choice.equals("change")){
				System.out.println("What is the new text file name? (Ex: test.txt)");
				textFile = sc.nextLine();
				arr = fillArray(textFile);
			}
			else if(choice.equals("check")){
				System.out.println("What word would you like to check for?");
				String check = sc.nextLine();
				int count = checksArray(arr, check);
				System.out.println(check + " shows up " + count + " times in the text.");
			}
			else if(choice.equals("common")){
				String common = mostCommon(arr);
				System.out.println("\""+common +"\""+ " is the most common word in the text.");
			}
			else{
				System.out.println("That is not a valid choice. Please try again.");
			}

			System.out.println("----------");
		}
	}


	/* ---------------------------------------------------------------------------------------
		The printsArray method prints the entire array given.
	*/
	public static void printsArray(String[] arr){
		System.out.println("--------------------------Printing Forward--------------------------");
		System.out.println();
		System.out.println("The text is: ");
		for(int i = 0; i < arr.length; i++){
			System.out.print(arr[i] + " ");
	}
		System.out.println();
		System.out.println("--------------------------Printing Forward--------------------------");
}


	/* ---------------------------------------------------------------------------------------
		The printsArrayBack method prints the entire array given in opposite order.
	*/
	public static void printsArrayBack(String[] arr){
		System.out.println("--------------------------Printing Backward--------------------------");
		System.out.println();
		System.out.println("The text is: ");
		for(int i = arr.length - 1; i >= 0; i--){
			System.out.print(arr[i] + " ");
	}
		System.out.println();
		System.out.println("--------------------------Printing Backward--------------------------");
	}


	/* ---------------------------------------------------------------------------------------
		The printsNumber method prints "num" words out of the entire given array.
		If the number is larger than the number of words in the array, it tells the user too large and to try again.
			This should immediately end the method.
	*/
	public static void printsNumber(String[] arr, int num){
		if(num > arr.length){
			System.out.println("That number is too large. Please try again.");
			return;
		}
		System.out.println("--------------------------Printing " + num + " Words--------------------------");
		System.out.println();
		System.out.println("The text is: ");
		for(int i = 0; i < num; i++){
			System.out.print(arr[i] + " ");
	}
		System.out.println();
		System.out.println("--------------------------Printing " + num + " Words--------------------------");
	}


	/* ---------------------------------------------------------------------------------------
		The checksArray method checks the given array for a given String.
		It counts the number of occurences that the given String shows up.
		The count is returned to the call.
	*/
	public static int checksArray(String[] arr, String check){
		int count = 0;
		for(int i = 0; i < arr.length; i++){
			if(arr[i].equals(check)){
				count = count + 1;
			}
		}
		return count;
	}


	/* ---------------------------------------------------------------------------------------
		The mostCommon method finds the most common word in the given array.
		It returns the String of the most common word.
		This is a harder method but is doable!
		Do this one last!
	*/
	public static String mostCommon(String[] arr){
		String mostCommonWord = arr[0];
		int mostCommonCount = 0;
		for(int i = 0; i < arr.length; i++){
			int currentCount = 0;
			for(int j = 0; j < arr.length; j++){
				if(arr[i].equals(arr[j])){
					currentCount++;
				}
			}
			if(currentCount > mostCommonCount){
				mostCommonCount = currentCount;
				mostCommonWord = arr[i];
			}
		}
		return mostCommonWord;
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
