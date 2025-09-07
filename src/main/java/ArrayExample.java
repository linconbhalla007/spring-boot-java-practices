public class ArrayExample {
    public static void main(String[]args){
        int[] myArray= new int[10];
        for (int i=0; i<10; i++){
            myArray[i]= (i+1)*3;

        }

        for(int num:myArray){
            System.out.println(" ----------"+num);
        }


    }
}
