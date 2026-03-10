import java.util.*;

public class Solution {

    public static boolean canWin(int leap, int[] game) {
         
        int n = game.length;
         
        Stack<Integer> stack = new Stack<>();
         stack.push(0);
          
        boolean visited[] = new boolean[n];

        while (!stack.isEmpty()) {
             int i = stack.pop();
            
            // win conditions

              if (i>=n) {
                  return true;
              }


              if (i < 0 || game[i] == 1 || visited[i]) {
                    continue;
              }

        }
        
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int q = scan.nextInt();
        while (q-- > 0) {
            int n = scan.nextInt();
            int leap = scan.nextInt();
            
            int[] game = new int[n];
            for (int i = 0; i < n; i++) {
                game[i] = scan.nextInt();
            }

            System.out.println( (canWin(leap, game)) ? "YES" : "NO" );
        }
        scan.close();
    }
}