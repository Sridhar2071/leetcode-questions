
class Solution {
    public static int height(TreeNode root) {
        if (root == null || (root.left == null && root.right == null))
            return 0;

        return 1 + Math.max(height(root.left), height(root.right));
    }
    public static void nthlevel(TreeNode root, int n, List<Integer> ans2) {
        if (root == null) return;

        if (n == 1) {
            ans2.add(root.val);
            return;
        }

        nthlevel(root.left, n - 1, ans2);
        nthlevel(root.right, n - 1, ans2);
    }
    public static void nthlevel2(TreeNode root, int n, List<Integer> ans2) {
        if (root == null) return;

        if (n == 1) {
            ans2.add(root.val);
            return;
        }

        nthlevel2(root.right, n - 1, ans2);
        nthlevel2(root.left, n - 1, ans2);
    }

    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();

        if (root == null) return ans;

        int n = height(root);

        for (int i = 0; i <= n; i++) {
            List<Integer> ans2 = new ArrayList<>();

            if (i % 2 == 0) {
                nthlevel(root, i + 1, ans2);
            } else {
                nthlevel2(root, i + 1, ans2);
            }

            ans.add(ans2);
        }

        return ans;
    }
}
