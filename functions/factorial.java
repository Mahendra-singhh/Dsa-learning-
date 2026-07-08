import java.util.*;
public class factorial {
    public static int factorial(int a){
        int newcount=1;
        for(int i=a;i>=1;i--){
            newcount=newcount*i;
            
        }
        return newcount;


    } 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        int result = factorial( a);
        System.out.println(result);
                
    }
    
}
