public class SingleNumber {
    // public int singleNumber(int[] nums) {
    //     List<Integer> list = new ArrayList<Integer>();
    //     for(int n: nums){
    //         if(list.contains(n)){
    //             list.remove(Integer.valueOf(n));
    //         }else{
    //             list.add(n);
    //         }
    //     }
    //     return list.get(0);
    // }
    public int singleNumber(int[] nums) {
        int result = 0;
        for(int n: nums){
            result ^= n;
        }
        return result;
    }
}
