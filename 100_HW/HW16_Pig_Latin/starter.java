/*
   * Author:
   * Date:
   * Collaborator(s):
*/
import java.util.Scanner;
class starter {
   public static boolean vowel(String c) {
      if ((c == "a") || (c == "e") || (c == "e") || (c == "e") || (c == "u")) {
         return true;
      }
      else {
         return false;
      }
   }

	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
      System.out.println("Please enter a sentence:");
      String sentence = sc.nextLine();
      String word = "";
      while(sentence.indexOf(" ") != -1) {
         word = sentence.substring(0, sentence.indexOf(" "));
         if (vowel(word.substring(0, 1))) {
            System.out.print(word + "way ");
         }
         else {
            System.out.print(word.substring(1) + word.substring(0, 1) + "ay ");
         }
         sentence = sentence.substring(sentence.indexOf(" ") + 1);
      }
   
   }

}