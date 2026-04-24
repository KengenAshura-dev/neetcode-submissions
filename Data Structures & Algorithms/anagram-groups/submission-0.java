class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // Map to group strings by their sorted version
        Map<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            // Step 1: Convert string to char array and sort
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars); // same key for all anagrams

            // Step 2: Group anagrams in the map
            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(s);
        }

        // Step 3: Return all grouped lists
        return new ArrayList<>(map.values());
    }
}
