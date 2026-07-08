import java.util.Scanner;

public class fibonacci {
    public static int fibo(int a){
        int result=1;
        for(int i=2;i<a;i++){
            result=result+i;}
            return result;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int res=fibo(a);
        System.out.println(res);
        
        
    }
    
}
