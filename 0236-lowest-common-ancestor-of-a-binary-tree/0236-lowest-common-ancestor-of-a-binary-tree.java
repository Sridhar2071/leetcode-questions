// /**
//  * Definition for a binary tree node.
//  * public class TreeNode {
//  *     int val;
//  *     TreeNode left;
//  *     TreeNode right;
//  *     TreeNode(int x) { val = x; }
//  * }
//  */
// class Solution {
//     public static boolean contains(TreeNode root, TreeNode node){
//         if(root==null) return false;
//         if(root==node) return true;
//         return (contains(root.left,node) ||  contains(root.right,node));
//     }
//     public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
//         if(p==root || q==root) return root;
//         if(p==q) return p;
//         boolean left= contains(root.left,p);
//         boolean right = contains(root.right,q);
//         if((left && right)||(!left && !right)) return root;
//         if(left && !right) return lowestCommonAncestor(root.left,p,q);
//         if(!left && right) return lowestCommonAncestor(root.right,p,q);
//         return root;
//     }
// }
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) {
            return root;
        }

        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        if (left != null && right != null) {
            return root;
        }

        return (left != null) ? left : right;
    }
}
