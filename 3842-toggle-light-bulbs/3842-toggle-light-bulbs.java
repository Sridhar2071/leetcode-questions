class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        for (int num : bulbs) {
            hm.put(num, hm.getOrDefault(num, 0) + 1);
        }
        
        List<Integer> ans = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : hm.entrySet()) {
            if (entry.getValue() % 2 != 0) { // Odd count means the bulb stays ON
                ans.add(entry.getKey());
            }
        }
        
        Collections.sort(ans); // Required: ascending order
        return ans;
    }
}
