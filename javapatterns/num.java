package javapatterns;

public class num {
    public static void main(String[] args) {
        int n = 7;
       
        
        // for(int i=n;i>=1;i--){
            
        //     for(int j=1;j<=i;j++){
        //     System.out.print(j);
        //     }
        
        // System.out.println();}
        
        // for(int i = 1;i<=n;i++){
        //     for(int j=1;j<=i;j++){
        //         System.out.print(count+" ");
        //         count=count+1;
        //     }
        //     System.out.println();
        // }
        for(int i = 1;i<=n;i++){
            for(int j=1;j<=i;j++){
                 int sum=i+j;
                if(sum%2==0){
                System.out.print("1");
               }else{
                System.out.print("0");
            }
            }System.out.println();
        }
    }
    
}
