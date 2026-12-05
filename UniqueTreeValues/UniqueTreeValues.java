import java.util.*;

public class UniqueTreeValues {
    HashSet<Integer> set = new HashSet<>();
    public int[] unique(TreeNode root) {
        if (root == null) return null;
        set.add(root.info);
        unique(root.left);
        unique(root.right);
        int[] unique_nums = set.stream().mapToInt(Integer::intValue).toArray(); 
        Arrays.sort(unique_nums);
        return unique_nums;
    }
}