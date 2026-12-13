class Solution {
    private String getAnagram(String str) {
        Map<Character, Integer> mp = new TreeMap<>();

        for(Character ch: str.toCharArray()) {
            mp.put(ch, mp.getOrDefault(ch, 0) + 1);
        }

        StringBuilder anagram = new StringBuilder();
        for(Character ch: mp.keySet()) {
            anagram.append(ch);
            anagram.append(mp.get(ch).toString());
        }

        return anagram.toString();
    }

    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> mp = new HashMap<>();

        for(String str: strs) {
            String anagram = getAnagram(str);

            if(mp.containsKey(anagram)) {
                List<String> group = mp.get(anagram);
                group.add(str);
            } else {
                mp.put(anagram, new ArrayList<String>(Arrays.asList(str)));
            }
        }

        List<List<String>> ans = new ArrayList<>();
        for(String key: mp.keySet()) {
            ans.add(mp.get(key));
        }

        return ans;
    }
}
