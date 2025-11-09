package Array_Easy;
import java.util.*;

// Input:
// n = 5,m = 5.
// arr1[] = {1,2,3,4,5}  
// arr2[] = {2,3,4,4,5}
// Output:
//  {1,2,3,4,5}

public class FindUnions {
    static int n;
    static int m;
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // n = sc.nextInt();
        // m = sc.nextInt();
        // int[] arr1 = new int[n];
        // int[] arr2 = new int[m];
        // for(int i=0; i<n; i++){
        //     arr1[i] = sc.nextInt();
        // }
        // for(int i=0; i<m; i++){
        //     arr2[i] = sc.nextInt();
        // }
        n = 5;
        m = 5;
        int arr1[] = {1,2,3,4,5};  
        int arr2[] = {2,3,4,4,5};

        findUnions(arr1,arr2);
    }

    private static void findUnions(int[] arr1, int[] arr2){
        //ArrayList<Integer> ans = new ArrayList<>();
        HashSet <Integer> s=new HashSet<>();
        for(int i=0; i<n; i++){
            s.add(arr1[i]);
        }
        for(int i=0; i<m; i++){
            s.add(arr2[i]);
        }
        for (int it: s){
            System.out.print(it + " ");
        }
    }
}
