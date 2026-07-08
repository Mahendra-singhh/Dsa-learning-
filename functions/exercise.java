import java.util.Scanner;

public class exercise {
    // public static int odd(int n){
    //     int sum=0;
    //     for(int i=1;i<=n;i++){
    //         if(i%2!=0){sum=sum+i;

    //         }          

    //     } 
    //     return sum;
    // }
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     int n = sc.nextInt();
    //     int sumofOdd=odd(n);
    //     System.out.println(sumofOdd);
        
    // }
     public static String greater(int n,int a){
        if(a>n){
            return a+ " is greater";
        }else if(a==n){
            String res="Both no are same";
            return res;
        }     
        return n+ " is greater";
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a = sc.nextInt();
        String result=greater(n,a);
        System.out.println(result);
        
    }
    
}
