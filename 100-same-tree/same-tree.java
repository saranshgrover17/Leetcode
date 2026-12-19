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
    public static boolean isSameTree(TreeNode p, TreeNode q) {
        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        
        list1 = traversal(p);
        list2 = traversal(q);

        return list1.equals(list2);
    }

    public static ArrayList<Integer> traversal(TreeNode root) {
        ArrayList<Integer> list = new ArrayList<>();
        Stack<TreeNode> st = new Stack<>();
        st.add(root);
        while(!st.empty()){
            TreeNode curr = st.pop();
            if(curr == null){
                list.add(null);
                continue;
            }
            list.add(curr.val);
            if(curr.right!=null){
                st.add(curr.right);
            }
            else if(curr.right==null){
                st.add(null);
            }
            if(curr.left!=null){
                st.add(curr.left);
            }
            else if(curr.left==null){
                st.add(null);
            }
        }
        return list;
    }
}