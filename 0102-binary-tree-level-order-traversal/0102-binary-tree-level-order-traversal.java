/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public static int height(TreeNode root) {
        if (root == null || (root.left == null && root.right == null))
            return 0;

        return 1 + Math.max(height(root.left), height(root.right));
    }
    public static void nthlevel(TreeNode root, int n, List<Integer> arr){
        if(root==null) return;
        if(n==1){
            arr.add(root.val);
            return;
        }
        nthlevel(root.left,n-1,arr);
        nthlevel(root.right,n-1,arr);
    }
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        // if(root==null) return ans;
        // int h=height(root)+1;
        // for(int i=1;i<=h;i++){
        //     List<Integer> arr = new ArrayList<>();
        //     nthlevel(root,i,arr);
        //     ans.add(arr);
        // }
        // by using queue
        Queue<TreeNode> q= new LinkedList<>();
        if(root!=null ) q.add(root);
        while(q.size()>0){
            List<Integer> arr = new ArrayList<>();
            int size=q.size();
            for(int i=0;i<size;i++){ 
                 TreeNode temp=q.poll();
                 arr.add(temp.val);
             if(temp.left!=null) q.add(temp.left);
             if(temp.right!=null) q.add(temp.right);
            }
            ans.add(arr);
        }
    return ans;
    }
}