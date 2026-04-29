import java.util.*;
class Node{
String val;
Node left,right;
Node(String v){val=v;}
}
public class TreeTraversalApp{
static void inorder(Node r){
if(r==null)return;
inorder(r.left);
System.out.print(r.val+" ");
inorder(r.right);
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
Node root=new Node("root");
root.left=new Node("home");
root.right=new Node("var");
root.left.left=new Node("user");
root.left.right=new Node("docs");
root.right.right=new Node("log");
inorder(root);
System.out.println();
preorder(root);
System.out.println();
postorder(root);
}
}