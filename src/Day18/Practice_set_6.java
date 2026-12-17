package Day18;

public class Practice_set_6 {
    static void main() {

//        Problem 1

//        float[] marks = {12.33f,13.44f,12.234f,125.66f,1456.77f};
//        float sum = 0;
//        for(float nums:marks){
//            sum+=nums;
//        }
//        System.out.println("The value of sum is:"+sum);

//        Problem 2

//        float[] marks = {12.33f,13.44f,12.234f,125.66f,1456.77f};
//        float num = 13.04f;
//        boolean isInArray = false;
//        for(float element:marks){
//            if(num == element){
//                isInArray = true;
//                break;
//            }
//        }
//        if(isInArray){
//            System.out.println("The value is present in array");
//        }else{
//            System.out.println("The value is not present in array");
//        }

//        Problem 3

//        int [][] mat1 = {{1,2,3},{4,5,6}};
//        int [][] mat2 = {{2,8,5},{3,9,7}};
//        int [][] result = {{0,0,0},{0,0,0}};
//        for(int i = 0;i<mat1.length;i++){
//            for(int j =0;j<mat1[i].length;j++){
//                System.out.format("Setting Valu for i=%d ad j=%d\n",i,j);
//                result[i][j] = mat1[i][j]+mat2[i][j];
//            }
//        }
//        for(int i = 0;i<result.length;i++){
//            for(int j = 0;j<result[i].length;j++){
//                System.out.print(result[i][j]+" ");
//            }
//            System.out.println();
//        }

//        Problem 4

//        int [] array = {1,2,3,4,5,6};
//        int l = array.length;
//        int n = Math.floorDiv(l,2);
//        int temp;
//        for(int i = 0;i<n;i++){
//            temp = array[i];
//            array[i] = array[l-i-1];
//            array[l-i-1] = temp;
//        }
//        for(int i = 0;i<array.length;i++){
//            System.out.print(array[i]+" ");
//        }

//        Problem 5

//        int[] arr = {1,2,3,4,5};
//        int max = Integer.MIN_VALUE;
//        for( int element:arr){
//            if(element>max){
//                max = element;
//            }
//        }
//        System.out.println("Maximum element is:"+max);

//        Problem 6

        boolean isSorted = false;
        int [] arr = {1,2,5,3,7};
        for(int i = 0;i<arr.length-1;i++){
            if(arr[i]>arr[i+1]){
                    isSorted = false;
            }
        }
        if(isSorted){
            System.out.println("Array is sorted");
        }else{
            System.out.println("Array is not sorted");
        }






    }
}
