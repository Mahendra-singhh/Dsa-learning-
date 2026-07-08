public class reverse {
    public static void main(String[] args) {
        StringBuilder jk=new StringBuilder("hello bhaiyo");
        for(int i=0;i<jk.length()/2;i++){
            int front = i;
            int back = jk.length()-1-i;
            jk.charAt(front)=jk.charAt(back);
        }
       
    }
        
}
