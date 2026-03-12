import java.util.Scanner;

public class string_02 {

        public static String getSmallestAndLargest(String s, int k) {
        String smallest = "";
        String largest = "";

               int start = 0;
               int end  = 3;
         
               System.out.println(s.length()/3);

        for (int i = 0; i < s.length()/3; i++) {
               

                //  String small = s.substring(start, end);  
                //  String larg  = s.substring(end,end+3);  
               
                  System.out.println(start+" "+end);
                  System.out.println(end+" "+(end+3));

                
                 start = end+3;
                 end   = end+6;
        }

          
        
            
        return smallest + "\n" + largest;
    }




     public static void main(String[] args) {
           Scanner scan = new Scanner(System.in);
        String s = scan.next();
        int k = scan.nextInt();
        scan.close();
      
        System.out.println(getSmallestAndLargest(s, k));
     }
}
