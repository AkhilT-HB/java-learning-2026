package dsa;

public class BinarySearch {

    public static void main(String[] args) {
        int[] arr = {3,5,7,9,11,13,15};

        int target = 13;

        System.out.println(binarySearch(arr,target));
    }

    static int binarySearch(int[] arr, int target){

        int low = 0;
        int high = arr.length - 1;

        while(low <= high){
            int mid = low + (high - low)/2;

            if(arr[mid] == target){
                return mid;
            }else if(arr[mid]<target){
                low = mid + 1;
            }else{
                high = mid - 1;
            }
        }


        return -1;
    }

}
