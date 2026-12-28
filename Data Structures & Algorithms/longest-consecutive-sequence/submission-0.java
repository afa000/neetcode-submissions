class Solution {
    public int longestConsecutive(int[] nums) {
        
        // I can use hashset for faster insertion and looking up
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        // used to keep track of max length
        int max = 0;
        // Loop through set to find out max length
        for (int num : set) {
            // used to keep track of curr length
            int count = 1;
            if (!set.contains(num - 1)) {
                while (set.contains(num + count)) {
                    count += 1;
                }
                if (count > max) {
                    max = count;
                } 
            }
        }
        return max;
    }
}
