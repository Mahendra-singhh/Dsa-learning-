import java.util.Scanner;

public class another {
    public static double power(double n,double x){
        double result=x;
        if(n==0){
            result=1;
            return result;
        }
        for(int i=2;i<=n;i++){
            result=result*x;
             }
        if(n<0){
        
             double finalresult=1/result;
             return finalresult;
        }
    
    return result;
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int x= sc.nextInt();
        int n= sc.nextInt();
        double result=power(n, x);
        System.out.println(result);

    }
    
}
