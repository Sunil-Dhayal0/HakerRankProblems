import java.util.Scanner;

public class palindrom{
   
      public static void main(String[] args) {
            
           Scanner sc=new Scanner(System.in);
        String A=sc.next();
        Boolean flage = true;
        
        for(int i = 0;i<=A.length();i++){
            
            int start = 0;
            int end   = A.length()-1;
            
            while(start != end){

                if(A.charAt(end)!=A.charAt(start)){
                      flage =  false;
                      break;
                }  
                
                start++;
                end--;
            }    
            
        }

            System.out.println(flage);

       sc.close();
      }


}