import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws Exception {
		//Creating File instance to reference text file in Java
        File text = new File("./passwords.txt");			// This file must be in the same folder as your java/class files.
     
        //Creating Scanner instance to read File in Java
        Scanner numLines = new Scanner(text);			// Scanner for counting number of lines
        Scanner sc = new Scanner(text);					// New Scanner for taking in the lines.
     
	 	// Count number of lines in text file.
		int count = 0; 
        while(numLines.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
			numLines.nextLine();
            count++;
        }  
		
		String [] passwords = new String[count];		// This is the array you will be using.

        //Reading each line of the file using Scanner class
		int i = 0;
        while(sc.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
            String line = sc.nextLine();
            passwords[i] = line;
			i++;
        }  
        String[] schar = {"!","@","#","$","%","^","&","*"};
        int S3Pass = 0;
        int S2Pass = 0;
        int S1Pass = 0;
        int NSPass = 0;
		for(int j = 0; j<passwords.length; j++){
            if((passwords[j].length()>=8)&&(passwords[j].contains(schar[0])||(passwords[j].contains(schar[1]))||(passwords[j].contains(schar[2]))||(passwords[j].contains(schar[3]))||(passwords[j].contains(schar[4]))||(passwords[j].contains(schar[5]))||(passwords[j].contains(schar[6]))||(passwords[j].contains(schar[7])))){
                S3Pass++;
            }
            else{
            if(passwords[j].contains(schar[0])||(passwords[j].contains(schar[1]))||(passwords[j].contains(schar[2]))||(passwords[j].contains(schar[3]))||(passwords[j].contains(schar[4]))||(passwords[j].contains(schar[5]))||(passwords[j].contains(schar[6]))||(passwords[j].contains(schar[7]))){
                S2Pass++;
            }
            else{
            if(passwords[j].length()>=8){
                S1Pass++;
             }
             else{
                NSPass++;
            }
          }
         }
        }
        System.out.println("There are "+S1Pass+" passwords of strength 1 with 8 or more characters long.");
        System.out.println("There are "+S2Pass+" passwords of strength 2 with a special symbol.");
        System.out.println("There are "+S3Pass+" passwords of strength 3 with both strength 1 and 2.");
        System.out.println("There are "+NSPass+" passwords with no strength.");
		
	}
}
