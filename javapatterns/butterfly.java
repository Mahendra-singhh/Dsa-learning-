package javapatterns;

public class butterfly {
    public static void main(String[] args) {
            int n=5;
            // for(int i=1;i<=n;i++){
            //     for(int j=1;j<=i;j++){
            //         System.out.print("x");
            //     }
            //     for(int j=1;j<=2*(n-i);j++){
            //         System.out.print(" ");
            //     }
            //     for(int j=1;j<=i;j++){
            //         System.out.print("x");
            //     }
            //         System.out.println();
            // }
            //   for(int i=n;i>=1;i--){
            //     for(int j=1;j<=i;j++){
            //         System.out.print("x");
            //     }
            //     for(int j=1;j<=2*(n-i);j++){
            //         System.out.print(" ");
            //     }
            //     for(int j=1;j<=i;j++){
            //         System.out.print("x");
            //     }
            //         System.out.println();
            // } solid rhombus
            
            for(int i=1;i<=n;i++){
                for(int j=1;j<=n-i;j++){
                    System.out.print(" ");
                }
                for(int j=1;j<=n;j++){
                    System.out.print("*");
                }
                System.out.println();
            }
            for(int i=1;i<=n;i++){
                for(int j=1;j<=n-i;j++){
                    System.out.print(" ");
                }
                int j=1;
                if(i==1||i==n|| j==1||j==n){
                    for(int j=1;j<=n;j++){
                    System.out.print("*");
                }
                else{
                    System.out.println(" ");
                }
                System.out.println();
            }
        
    }
    }
