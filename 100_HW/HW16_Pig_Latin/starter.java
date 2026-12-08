/*
   * Author:
   * Date:
   * Collaborator(s):
*/
import java.util.Scanner;
class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
      System.out.println("Please enter a sentence:");
      String sentence = sc.nextLine();
      String[] vowel = {"a", "e", "i", "o", "u"};
      String[] word = sentence.split(" ");
      for(int i = 0; i < word.length; i++){
         String firstLetter = word[i].substring(0,1);
         String restOfWord = word[i].substring(1);
         if(word[i].length()!=1){
         String firsttwoLetters = word[i].substring(0,2);
         String restOfWord2 = word[i].substring(2);
         if(firstLetter.equals(vowel[0])||firstLetter.equals(vowel[1])||firstLetter.equals(vowel[2])||firstLetter.equals(vowel[3])||firstLetter.equals(vowel[4])){
            System.out.print(restOfWord+ "-"+firstLetter+"way ");
         }
         else if(firsttwoLetters.compareTo(vowel[0])!=0 && firsttwoLetters.compareTo(vowel[1])!=0 && firsttwoLetters.compareTo(vowel[2])!=0 && firsttwoLetters.compareTo(vowel[3])!=0 && firsttwoLetters.compareTo(vowel[4])!=0){
            System.out.print(restOfWord +"-"+firstLetter + "ay ");
         }
         else{
            System.out.print(restOfWord +"-"+ firstLetter + "ay ");
         }
         }
         else{
            System.out.print(word[i]+"-way ");
            }
         }
      }
	}
