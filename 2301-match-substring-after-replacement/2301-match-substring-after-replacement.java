class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        // Step 1: Store all valid character replacements
        HashMap<Character, HashSet<Character>> map = new HashMap<>();

        for (char[] mapping : mappings) {
            char oldChar = mapping[0];
            char newChar = mapping[1];

            map.putIfAbsent(oldChar, new HashSet<>());
            map.get(oldChar).add(newChar);
        }

        // Step 2: Try every possible starting position in s
        for (int i = 0; i <= s.length() - sub.length(); i++) {

            boolean match = true;

            // Step 3: Compare characters of sub with s
            for (int j = 0; j < sub.length(); j++) {

                char sChar = s.charAt(i + j);
                char subChar = sub.charAt(j);

                // Characters are already equal
                if (sChar == subChar) {
                    continue;
                }

                // Check whether replacement is possible
                if (!map.containsKey(subChar) ||
                    !map.get(subChar).contains(sChar)) {

                    match = false;
                    break;
                }
            }

            // All characters matched
            if (match) {
                return true;
            }
        }

        return false;
    }
}