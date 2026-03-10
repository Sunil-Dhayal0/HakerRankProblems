import java.util.Scanner;

public class String_01 {
    public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);
          String A =  sc.next();
          String B =  sc.next();
          String C =  A+B;
  
          System.out.println(C.length());
          
          if (A.compareTo(B) > 0 ) {
              System.out.println("YES");
          }else{
            System.out.println("NO");
          }
           String CapitalizedA =  A.substring(0,1).toUpperCase() + A.substring(1);
           String CapitalizedB = B.substring(0,1).toUpperCase() + A.substring(1);
           System.out.println(CapitalizedA+" "+CapitalizedB);
             
          sc.close();
        
    }
}
