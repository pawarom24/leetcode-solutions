public class InfiniteArray {
    public static void main(String[] args) {
        int arr[] = {3,5,7,9,10,90,100,130,140,160,170};
        System.out.println(ans(arr, 10)); // Output: 4
    }
    public static int ans(int[] arr,int target){
        //first find the range
        // first starting with length of two elements
        int start = 0;
        int end = 1;

        while(target > arr[end]){
            int newStart = end + 1;
            //double the box value
            end = end + (end - start + 1) * 2;
            start = newStart;
        }
        return binarySearch(arr,target,start,end);
    }
    // we applied binary search on the each box
    static int binarySearch(int[] arr,int target,int start,int end){
        while(start <= end){
            int mid = start + (end - start)/2;
            if(target < arr[mid]){
                end = mid - 1;
            }else if(target > arr[mid]){
                start = mid + 1;
            }else{
                return mid;
            }
        }
        return -1;
    }
}
