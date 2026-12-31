class Solution {

    // Format: <length>#<word><length>#<word>...
    // Example: ["co#de", "hi"] -> "5#co#de2#hi"
    public String encode(List<String> strs) {
        StringBuilder str = new StringBuilder();
        for (String string : strs) {
            str.append(string.length());   // how many characters to read
            str.append('#');               // marks where the length ends
            str.append(string);            // the word itself
        }
        return str.toString();
    }

    public List<String> decode(String str) {
        List<String> strs = new ArrayList<>();
        int i = 0;                         // start of the current length

        while (i < str.length()) {
            // find the '#' that ends the length
            int j = i + 1;
            while (str.charAt(j) != '#') {
                j++;
            }

            // digits from i up to (not including) j
            int size = Integer.parseInt(str.substring(i, j));

            // take exactly size characters after the '#'
            strs.add(str.substring(j + 1, j + size + 1));

            // jump past this word to the next length
            i = j + size + 1;
        }
        return strs;
    }
}