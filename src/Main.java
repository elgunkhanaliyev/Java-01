public class Main {
    public static void main(String[] args) {
        int[] arr={1,3,6,2,8,4};
        int target=4;
        int result=linearSearch(arr,target);
        if (result!=1){
            System.out.println("Found at index " + result);
        }
        else System.out.println("Not found");

    }
    public static int linearSearch(int[] arr,int target){
        for (int i = 0; i<arr.length; i++){
            if(arr[i]==target){
                return i;
            }

        }
        return -1;
    }
}
