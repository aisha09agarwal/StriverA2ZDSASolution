package Array_Easy;

public class CheckSortedArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};

        if(arr.length == 1){
            System.out.println("True");
            return;
        }
        for(int i=0; i<arr.length - 1; i++){
            if(arr[i+1] < arr[i]){
                System.out.println("False");
                return;
            }
        }
        System.out.println("True");
    }
}
