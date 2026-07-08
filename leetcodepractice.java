import java.util.Scanner;

public class leetcodepractice {

    public static void main(String[] args) {
        int flag=1;
        int io=1;
        int po=1; 
        System.out.println("Enter Size of Array");
        Scanner sc = new Scanner(System.in);
        int Size_of_Array=sc.nextInt();
        System.out.println("Enter Array elements");
        int Array[]=new int[Size_of_Array];
        for(int i =0;i<Size_of_Array;i++){
            int nu=sc.nextInt();
            Array[i]=nu;
        }
        System.out.println("Enter Target number");
        int Target=sc.nextInt();
        
        for(int i=0;i<Size_of_Array;i++){
            for(int j=i;j<Size_of_Array;j++){
                if(Array[j]+Array[i]==Target){
                    flag=0;
                    io=i;
                    po=j;
                    break;
                }
                if(flag==0){
                    break;
                }
            }
        }
        if (flag==0) {
            System.out.println(io+" and "+po+" are the indiciies of the two numbers");
            
        }
    }
}