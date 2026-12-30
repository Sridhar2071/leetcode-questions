class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> hm = new HashMap<>();
        for(String ch: arr){
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
       for(String str: arr){
        if(hm.get(str)==1){
            k--;
            if(k==0)return str;
        }
       }
    return "";
        }
    }