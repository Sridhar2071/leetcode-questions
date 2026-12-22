class Solution {
    public int minDeletion(String s, int k) {
       HashMap<Character,Integer> hm = new HashMap<>();
       for(char ch : s.toCharArray()){
        hm.put(ch,hm.getOrDefault(ch,0)+1);
       } 
       int n=hm.size();
       if(n<=k) return 0;
       int arr[] = new int[n];
       int i=0;
       for(int value: hm.values()){
        arr[i++]=value;
       }
       Arrays.sort(arr);
       int d=0;
       for(int j=0;j<n-k;j++){
            d+=arr[j];
       }
       return d;
    }
}