package darray;
import java.util.*;
public class first {
    public static void main(String[] args) {
        
    
    Scanner sc = new Scanner(System.in);
    int row = sc.nextInt();
    int col = sc.nextInt();
    int num[][]=new int[row][col];
    for(int i=0;i<row;i++){
        for(int j=0;j<col;j++){
            num[i][j]=sc.nextInt();
        }
    }
    for(int i=0;i<row;i++){
        System.out.println("");
        for(int j=0;j<col;j++){
            System.out.print(num[i][j]+" ");

        }
              
     }
     System.out.println("Enter number to find");
     int s=1;
     int x=1;
boolean flag= false;
     int fin=sc.nextInt();
      for(int i=0;i<row;i++){
        System.out.println("");
        for(int j=0;j<col;j++){
            if(num[i][j]==fin){
                System.out.println("number found on row "+"("+i+","+j+")");
                flag=true;
                 break;
            }}}
            if(flag==false){
               System.out.println("number not found");
            }
        

        }

}