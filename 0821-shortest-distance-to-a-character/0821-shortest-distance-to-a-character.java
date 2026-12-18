class Solution {
    public int[] shortestToChar(String s, char c) {
        ArrayList<Integer> ans = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            int min = Integer.MAX_VALUE;

            for (int j = 0; j < s.length(); j++) {
                if (s.charAt(j) == c) {
                    min = Math.min(min, Math.abs(i - j));
                }
            }

            ans.add(min);
        }
        int[] result = new int[s.length()];
            for(int k = 0;k<s.length();k++){
                result[k] = ans.get(k);
            }
        return result;
    }
}