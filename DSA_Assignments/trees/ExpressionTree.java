class Node{
String val;
Node left,right;
Node(String v){val=v;}
}
public class ExpressionTree{
static void inorder(Node r){
if(r==null)return;
if(r.left!=null) System.out.print("(");
inorder(r.left);
System.out.print(r.val);
inorder(r.right);
if(r.right!=null) System.out.print(")");
}
static void preorder(Node r){
if(r==null)return;
System.out.print(r.val+" ");
preorder(r.left);
preorder(r.right);
}
static void postorder(Node r){
if(r==null)return;
postorder(r.left);
postorder(r.right);
System.out.print(r.val+" ");
}
public static void main(String[] args){
Node root=new Node("*");
root.left=new Node("+");
root.right=new Node("-");
root.left.left=new Node("3");
root.left.right=new Node("5");
root.right.left=new Node("8");
root.right.right=new Node("2");
postorder(root);
System.out.println();
inorder(root);
System.out.println();
preorder(root);
}
}