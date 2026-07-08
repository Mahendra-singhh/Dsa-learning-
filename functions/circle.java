import java.util.*;
 public class circle {
//     public static double circum(double r){
//         double circume=2*Math.PI*r;
//         return circume;
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         double r = sc.nextDouble();
//         double result =circum(r);
//         System.out.println(result+" is the circumference of the circle");

//     }Write a program to enter the numbers till the user wants 
// and at the end it should display the count of positive, negative 
// and zeros entered. 


public static void main(String[] args) {
    System.out.println("Enter you numbers and press 555 to stop");
    int positive=0;
    int negative=0;
    int zero=0;
    for(int i=1;i<5;){
         Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    if(n==555){
        System.out.println("number of positive "+positive );
        System.out.println("negatives integers are"+negative);
        System.out.println("and zeroes are " +zero);
break;
    }else if(n==0){
        zero=zero+1;
    }else if(n>0){
        positive=positive+1;
    }else if(n<0){
        negative=negative+1;
        
    }

    }
}
}


