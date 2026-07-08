public class selection {

    public static void main(String[] args) {
        
     int[] array={1,8,5,9,6,3,74,65,8,5,87,474,5,85,4,52,85};
        for(int i=0;i<array.length-1;i++){
            int minindex=i;
            for(int j=i+1;j<array.length;j++){
                if (array[j]<array[minindex]) {
                    minindex=j;

                }}
              int temp=array[i];
              array[i]=array[minindex];
              array[minindex]=temp;

            
        }
        for(int i=0;i<array.length;i++){
            System.out.print(array[i]+" ");
        }
    
    
}}
