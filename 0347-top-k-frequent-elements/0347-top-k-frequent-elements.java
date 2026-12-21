class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> hm = new HashMap<>();
        if(nums.length<=1) return nums;
        for(int num : nums){
            hm.put(num,hm.getOrDefault(num,0)+1);
        }
        // int arr[] = new int[k];
        // int i=0;
        // for(int value : hm.keySet()){
        //     if(i==k) break;
        //     arr[i++]=value; 
        // }
        List<Map.Entry<Integer, Integer>> list =
            new ArrayList<>(hm.entrySet());
        list.sort( Map.Entry.<Integer, Integer>comparingByValue().reversed());
        int[] arr = new int[k];
        for (int i = 0; i < k; i++) {
            arr[i] = list.get(i).getKey();
        }
        return arr;
    }
}