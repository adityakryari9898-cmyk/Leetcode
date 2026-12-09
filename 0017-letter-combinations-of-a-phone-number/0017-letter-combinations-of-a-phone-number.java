import java.util.*;

class Solution {

    public List<String> letterCombinations(String digits) {

        List<String> result = new ArrayList<>();

        if (digits.length() == 0) {
            return result;
        }

        String[] phone = {
            "", "", "abc", "def",
            "ghi", "jkl", "mno",
            "pqrs", "tuv", "wxyz"
        };

        backtrack(result, digits, phone, 0, "");

        return result;
    }

    public void backtrack(List<String> result,
                          String digits,
                          String[] phone,
                          int index,
                          String current) {

        if (index == digits.length()) {
            result.add(current);
            return;
        }

        String letters = phone[digits.charAt(index) - '0'];

        for (int i = 0; i < letters.length(); i++) {

            backtrack(result, digits, phone,
                      index + 1,
                      current + letters.charAt(i));
        }
    }
}