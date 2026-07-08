import bank.Account;
class Shape {
    String color;
   
    
}
 class Triangle extends Shape {
     int len;
     int bre;
      public void Trianglearea(int len,int bre){
        System.out.println((.5)*len*bre);
    }

          

}
    


public class inheritence {
    public static void main(String[] args) {
    Triangle t1 =new Triangle();
        t1.color="pink";
        t1.len=10;
        t1.bre=4;
        System.out.println(t1.color);
        System.out.println(t1.bre);
        System.out.println(t1.len);
        t1.Trianglearea(t1.len,t1.bre);
     
    

    Account firscu=new Account();
    firscu.name="Hello";
    System.out.println(firscu.name);





    }
    
}
