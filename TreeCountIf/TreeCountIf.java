public class TreeCountIf {
    int count = 0;
    public int count(TreeNode tree, int thresh) {
        if (tree == null) return count;
        if (tree.info > thresh) count++;
        else {}
        count(tree.left, thresh);
        count(tree.right, thresh);
        return count;
    }
}