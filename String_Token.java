import java.util.Scanner;

public class String_Token {
     public static void main(String[] args) {
             Scanner scan = new Scanner(System.in);
        String s = scan.nextLine().trim();
            
        
         
        String[] words  = s.split("[ ,?']");
          System.out.println(words.length);
          for (String word : words) {
                System.out.println(word);
          }

        scan.close();
     }   
}
