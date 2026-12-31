class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // 1. Count how often each number appears
        HashMap<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        // 2. Make one empty bucket per possible frequency (0 to n)
        List<List<Integer>> bucket = new ArrayList<>();
        for (int i = 0; i <= nums.length; i++) {
            bucket.add(new ArrayList<>());
        }

        // 3. Put each number in the bucket for its frequency
        for (int key : freq.keySet()) {
            bucket.get(freq.get(key)).add(key);
        }

        // 4. Read from the highest frequency down until we have k
        int[] res = new int[k];
        int count = 0;
        for (int i = bucket.size() - 1; i > 0; i--) {
            for (int num : bucket.get(i)) {
                res[count++] = num;
                if (count == k) {
                    return res;
                }
            }
        }
        return res;
    }
}