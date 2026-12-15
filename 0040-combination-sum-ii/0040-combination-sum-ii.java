
import java.util.*;

class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(candidates);

        findCombinations(candidates, target, 0,
                         new ArrayList<>(), result);

        return result;
    }

    public void findCombinations(int[] candidates, int target,
                                 int start, List<Integer> current,
                                 List<List<Integer>> result) {

        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = start; i < candidates.length; i++) {

            // Skip duplicate numbers
            if (i > start && candidates[i] == candidates[i - 1]) {
                continue;
            }

            if (candidates[i] > target) {
                break;
            }

            current.add(candidates[i]);

            // Move to next index (number used only once)
            findCombinations(candidates, target - candidates[i],
                             i + 1, current, result);

            // Backtracking
            current.remove(current.size() - 1);
        }
    }
}
