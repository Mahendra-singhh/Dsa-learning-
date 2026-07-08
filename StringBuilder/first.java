public class first {

    public static void main(String[] args) {
        StringBuilder dj= new StringBuilder("Hello I am under the water lorem 45");
        dj.setCharAt(2, 'l');
        dj.insert(2, 'o');
        dj.append('y');
        dj.delete(5, 12);
        System.out.println(dj);
        
    }
}