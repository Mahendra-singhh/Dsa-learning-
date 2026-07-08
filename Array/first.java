
package Array;
import java.util.*;

public class first {
    public static void main(String[] args) {
        // int[] num = new int[5];
        // num[0]=93;
        // num[1]=45;
        Scanner sc = new Scanner(System.in);
        int size= sc.nextInt();
        int number[]= new int[size];
        for(int j=0;j<size;j++){
            int d=sc.nextInt();
            number[j]=d;
        }
        
        // int num[]={98,75,49};
        // num[2]=k;
        // System.out.println(num[1]);
        for(int i=0;i<size;i++){
           System.out.print(number[i]);

        }
    }

    
}