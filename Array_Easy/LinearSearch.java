package Array_Easy;

public class LinearSearch {
    public static void main(String[] args) {
        int[] arr = {1, 6, 8, 90, 44};
        int n = 9;
        linearSearch(arr, arr.length, n);
    }

    private static void linearSearch(int[] arr, int length, int num){
        for(int i=0; i<length; i++){
            if(arr[i] == num){
                System.out.println(i);
                return;
            }
        }
        System.out.println("-1");
    }
}
