package dsa;

public class ArrayProblems {

    public static void main(String[] args) {
        int[] findSecondLargestArray = {10, 10, 5, 20, 20};
        System.out.println("Second largest element is: " + findSecondLargestElement(findSecondLargestArray));
    }

    static int findSecondLargestElement(int[] arr){

        int largest = arr[0];
        int secondLargest = arr[1];

        for(int i=2;i<arr.length;i++){
            if(arr[i] != largest && arr[i]>=largest){
                secondLargest = largest;
                largest = arr[i];
            }else if(arr[i] != secondLargest && arr[i]>=secondLargest){
                secondLargest=arr[i];
            }
        }
        return secondLargest;
    }
}


