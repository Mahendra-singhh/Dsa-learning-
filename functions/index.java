import java.util.*;

public class index {
    public static int sum(int a, int b){
        int add = (a+b);
        return add;
    }
// public static void printmyname(String name){
//     System.out.println(name);
//     return;

// }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        // String name = sc.nextLine();
        // printmyname(name);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int result=sum(a,b);
        System.out.println(result);
    }
}