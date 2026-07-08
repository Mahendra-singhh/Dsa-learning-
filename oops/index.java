

class Car{
    int age;
    String name;

    public void prininfo(int age){
        System.out.println(age);
    }
    public void prininfo(String name){
        System.out.println(name);

    }
    public void prininfo(String name,int age){
        System.out.println(name+" "+age);
    }
    Car(String name,int age){
        this.name=name;
        this.age=age;

    }

}


public class index {
    public static void main(String[] args) {
            Car newcar= new Car("alto",12);
            newcar.prininfo(newcar.name);
            newcar.prininfo(newcar.age);
            newcar.prininfo(newcar.name,newcar.age);


    }

    
}
