class Solution {

    List<String> result = new ArrayList<>();
    HashMap<Character, String> mp = new HashMap<>();

    private void Solve(int idx, String s, StringBuilder temp) {

        if (idx >= s.length()) {
            result.add(temp.toString());
            return;
        }

        char ch = s.charAt(idx);
        String str = mp.get(ch);

        for (int i = 0; i < str.length(); i++) {

            temp.append(str.charAt(i));

            Solve(idx + 1, s, temp);

            temp.deleteCharAt(temp.length() - 1);
        }
    }

    public List<String> letterCombinations(String digits) {

        if (digits.length() == 0) {
            return result;
        }

        mp.put('2', "abc");
        mp.put('3', "def");
        mp.put('4', "ghi");
        mp.put('5', "jkl");
        mp.put('6', "mno");
        mp.put('7', "pqrs");
        mp.put('8', "tuv");
        mp.put('9', "wxyz");

        Solve(0, digits, new StringBuilder());

        return result;
    }
}