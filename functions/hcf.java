import java.util.Scanner;

public class hcf {

    public static int hcmf (int a,int b){
        int hcf=0;
        int limit=Math.min(a, b);
        
        for(int i = 1;i<=limit;i++){
            if(a%i==0 & b%i==0){
                hcf=i;
         } 
        }return hcf;

        }
    
    
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int result=hcmf(a, b);
        System.out.println(result+" is the greatest common divisor");

        
    }
    
}
