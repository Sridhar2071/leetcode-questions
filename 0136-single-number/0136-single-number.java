import java.util.*;
class Solution {
    public int singleNumber(int[] nums) {
       
//         HashMap<Integer,Integer>hm=new HashMap<>();
//         for(int num:nums){
//           hm.put(num, hm.getOrDefault(num, 0) + 1);
//         }
//         for (int key : hm.keySet()) {
//     if (hm.get(key) == 1) {
//         return key;
//     }
// }
// return 0;
        int ans=0;
        for(int num:nums){
            ans^=num;
        }
        return ans;
     
    }
}