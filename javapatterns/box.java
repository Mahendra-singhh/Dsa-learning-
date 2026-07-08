package javapatterns;

public class box {
    public static void main(String[] args) {
        int l = 10;
        int b = 5;
        int k = 1;
        for(int i =1;i<=l;i++){
            if (i==1|| i==l) {
            for(k =1;k<=b;k++){
        System.out.print("*");
        }}
        else{
            for(k=1;k<=b;k++){
            if (k==1 || k==b) {
                System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
        }
        }
        System.out.println();
    }
    
}}
