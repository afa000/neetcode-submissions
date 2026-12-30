class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> anagrams = new HashMap<>();

        for (String word : strs) {
            int[] freq = new int[26];
            for (char letter : word.toCharArray()) {
                freq[letter - 'a']++;
            }

            // Convert the int[] into a String key so HashMap compares values, not memory addresses
            String key = Arrays.toString(freq);
            
            anagrams.putIfAbsent(key, new ArrayList<>());
            anagrams.get(key).add(word);
        }

        return new ArrayList<>(anagrams.values());
    }
}
