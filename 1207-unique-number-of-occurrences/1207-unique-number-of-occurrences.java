class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int arrs : arr){
            hm.put(arrs,hm.getOrDefault(arrs,0)+1);
        }
        HashSet<Integer> hs = new HashSet<>();
          for (int freq : hm.values()) {
            if (!hs.add(freq)) {
                return false;
            }
        }
        return true;
    }
}