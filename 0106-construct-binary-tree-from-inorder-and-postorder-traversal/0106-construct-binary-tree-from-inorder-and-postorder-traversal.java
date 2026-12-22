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
    public TreeNode build(int inLo, int inHi, int pLo, int pHi, int[] in, int[] post){
        if(inLo > inHi || pLo > pHi) return null;
        int val = post[pHi];
        TreeNode root = new TreeNode(val);
        int r = 0;
        for(int i=inLo; i<=inHi; i++){
            if(in[i] == val){
                r = i;
                break;
            }
        }
        int cnt = r - inLo;
        root.left = build(inLo, r-1, pLo, pLo+cnt-1, in, post);
        root.right = build(r+1, inHi, pLo+cnt, pHi-1, in, post);
        return root;

    }
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        int n = inorder.length;
        return build(0, n-1, 0, n-1, inorder, postorder);
    }
}