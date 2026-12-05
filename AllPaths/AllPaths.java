import java.util.*;

public class AllPaths {
    ArrayList<String> rtolpaths = new ArrayList<>();
    public String[] paths(TreeNode t) {
        if (t == null) return new String[0];
        rtolpaths.clear();
        individualpaths(t);
        Collections.sort(rtolpaths);
        String[] strrtolpaths = rtolpaths.toArray(new String[0]);
        return strrtolpaths;
    }
    ArrayList<String> rounds = new ArrayList<>();
    private void individualpaths(TreeNode t) {
        if (t == null) return;
        String x = Integer.toString(t.info);
        rounds.add(x);
        if (t.left == null && t.right == null) {
            rtolpaths.add(String.join("->", rounds));
        }
        individualpaths(t.left);
        individualpaths(t.right);
        rounds.remove(rounds.size() - 1);
    }
}