class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        
        List<List<Integer>> buckets = new ArrayList<>();
        for (int i = 0; i <= nums.length; i++) {
            buckets.add(new ArrayList<>());
        }

        for (int key : freq.keySet()) {
            buckets.get(freq.get(key)).add(key);
        }

        int[] res = new int[k];
        int count = 0;
        for (int i = buckets.size() - 1; i > 0; i--) {
            for (int num : buckets.get(i)) {
                res[count++] = num;
                if (count == k) {
                    return res;
                }
            }
        }
        return res;
    }
}
