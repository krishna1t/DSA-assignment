class Node{
int val;
Node left,right;
Node(int v){val=v;}
}
public class BSTConstruction{
static Node insert(Node r,int v){
if(r==null)return new Node(v);
if(v<r.val) r.left=insert(r.left,v);
else r.right=insert(r.right,v);
return r;
}
static void inorder(Node r){
if(r==null)return;
inorder(r.left);
System.out.print(r.val+" ");
inorder(r.right);
}
public static void main(String[] args){
int[] a={50,30,70,20,40,60,80,10,25};
Node root=null;
for(int x:a) root=insert(root,x);
inorder(root);
}
}