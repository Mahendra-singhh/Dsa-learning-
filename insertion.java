public class insertion {
    public static void main(String[] args) {
        int[] array={5,9,6,4,5,1,4,5,7,5,4,5,7,5};

        for(int i=0;i<array.length-1;i++){
            int sorted=i;
            for(int j=array.length;j<i;j++){
                if(array[j]>array[i+1]){
                    int temp =array[i];
                    array[i]=array[i+1];
                    array[i+1]=temp;
                }
            
            
            
            
                    
                

            }
        }
        for(int i=0;i<array.length;i++){
            System.out.print(array[i]+" ");
        }
    }
}
