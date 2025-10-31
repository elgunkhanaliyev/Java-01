public class Main2 {
    public static void main(String[] args) {
        int[] arr={1,8,3,4,2,6,12,3};
        int target=12;
        int result=binarySearch(arr,target);
        if (result!=-1) {
            System.out.println("Found at "+result);
        }
        else {
            System.out.println("Not found");
        }
    }
    public static int binarySearch(int[] arr,int target){
        int start=0;
        int end=arr.length-1;
        while (start<=end){
            int mid=start+(end-start)/2;
            if (arr[mid]==target) {
                return mid;
            } else if (arr[mid]<target) {
                start=mid+1;
            }
            else {
                end=mid-1;
            }
        }
        return -1;
    }
}
