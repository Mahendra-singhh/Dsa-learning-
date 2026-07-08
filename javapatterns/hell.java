package javapatterns;
import java.util.*;
public class hell {
    public static void main(String[] args) {
        System.out.println("First Enter no of Rows then Columns ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j = 1 ;j<=k;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
