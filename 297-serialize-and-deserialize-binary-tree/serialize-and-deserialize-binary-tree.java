/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb=new StringBuilder();
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            int s=q.size();
            for(int i=0;i<s;i++){
                TreeNode curr=q.poll();
                if(curr!=null){
                    q.offer(curr.left);
                    q.offer(curr.right);
                    sb.append(String.valueOf(curr.val));
                    sb.append(',');
                }
                else{
                    sb.append("null");
                    sb.append(',');
                }
            }
        }
        int i=sb.length()-1;
        while(i>0 &&!Character.isDigit(sb.charAt(i))){
            i--;
        }
        sb.delete(i+1,sb.length());
        if(sb.isEmpty() || sb.charAt(0)=='n') sb=new StringBuilder("null");
        return sb.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if(data.isEmpty() || data.charAt(0)=='n') return null;
        String arr[]=data.split(",");
        Queue<TreeNode> q=new LinkedList<>();
        int i=0;
        TreeNode root=new TreeNode(Integer.parseInt(arr[i]));
        q.offer(root);
        i++;
        while(!q.isEmpty() && i<arr.length){
            TreeNode cur=q.poll();
            if(!arr[i].equals("null")){
                cur.left=new TreeNode(Integer.parseInt(arr[i]));
                q.offer(cur.left);
            }
            i++;
            if(i<arr.length &&!arr[i].equals("null")){
                cur.right=new TreeNode(Integer.parseInt(arr[i]));
                q.offer(cur.right);
            }
            i++;
        }
        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));