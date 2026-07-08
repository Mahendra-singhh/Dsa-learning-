import java.util.Scanner;

public class newdd {
    public static void main(String[]args){
        System.out.println("Enter you email");
        Scanner sc=new Scanner(System.in);
        String email=sc.nextLine();
        int flag=0;

        for(int i = 0;i<email.length();i++){
            if(email.charAt(i)=='@'){
                String user =email.substring(0, i);
                System.out.println(user+ " is your user name");
                flag=1;
                break;
            }
           }
           if(flag==0){
            System.out.println("Not a valid email");
           }
    }
    
}
