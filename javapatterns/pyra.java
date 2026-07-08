package javapatterns;

public class pyra {
    public static void main(String[] args) {
        int l=8;
        for(int i = 1;i<=l;i++){
            for(int j=1;j<=l-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){

                System.out.print("*");
            }
        System.out.println();
        }   
    }
    
}
