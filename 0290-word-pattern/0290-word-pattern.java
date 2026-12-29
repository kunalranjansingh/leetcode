class Solution {
    public boolean wordPattern(String pattern, String s) {

        String[] words = s.split(" ");

        if(pattern.length() != words.length) return false;

        HashMap<Character, String> map = new HashMap<>();
        HashMap<String, Character> map2 = new HashMap<>();

        for(int i = 0; i < pattern.length(); i++) {

            char ch = pattern.charAt(i);
            String word = words[i];

            if(map.containsKey(ch) && !map.get(ch).equals(word)) {
                return false;
            }

            if(map2.containsKey(word) && map2.get(word) != ch) {
                return false;
            }

            map.put(ch, word);
            map2.put(word, ch);
        }

        return true;
    }
}