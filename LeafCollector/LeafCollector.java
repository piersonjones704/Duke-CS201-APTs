import java.util.*;

public class LeafCollector {
    ArrayList<String> rounds = new ArrayList<>();
    public String[] getLeaves(TreeNode tree) {
        ArrayList<String> leafvals = new ArrayList<>();
        if (tree == null) return new String[0];
        while (tree != null) {
            rounds.clear();
            tree = leafremover(tree);
            leafvals.add(String.join(" ", rounds));
        }
        String[] strleafvals = leafvals.toArray(new String [0]);
        return strleafvals;
    }
    public TreeNode leafremover(TreeNode tree) {
        if (tree == null) return tree;
        String x = Integer.toString(tree.info);
        if (tree.left == null && tree.right == null) {
            rounds.add(x);
            tree = null;
            return tree;
        }
        tree.left = leafremover(tree.left);
        tree.right = leafremover(tree.right);
        return tree;
    }
}


