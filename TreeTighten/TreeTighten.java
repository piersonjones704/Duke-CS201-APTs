public class TreeTighten {
    public TreeNode tighten(TreeNode t) {
        if (t == null) {
            return null;
        }    
        t.left = tighten(t.left);
        t.right = tighten(t.right);
        // does t have a child?
        if (t.left != null && t.right == null) {
            return t.left;
        }
        if (t.left == null && t.right != null) {
            return t.right;
        }
        return t;
    }
}