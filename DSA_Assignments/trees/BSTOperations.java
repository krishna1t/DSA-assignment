class Node{
int val;
Node left,right;
Node(int v){val=v;}
}
public class BSTOperations{
static Node insert(Node r,int v){
if(r==null)return new Node(v);
if(v<r.val) r.left=insert(r.left,v);
else r.right=insert(r.right,v);
return r;
}
static Node min(Node r){
while(r.left!=null) r=r.left;
return r;
}
static Node delete(Node r,int v){
if(r==null)return null;
if(v<r.val) r.left=delete(r.left,v);
else if(v>r.val) r.right=delete(r.right,v);
else{
if(r.left==null) return r.right;
if(r.right==null) return r.left;
Node t=min(r.right);
r.val=t.val;
r.right=delete(r.right,t.val);
}
return r;
}
public static void main(String[] args){
int[] a={15,10,20,8,12,17,25};
Node root=null;
for(int x:a) root=insert(root,x);
root=delete(root,10);
root=insert(root,14);
System.out.println(root.val);
}
}