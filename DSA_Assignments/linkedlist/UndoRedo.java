class Node{
String state;
Node prev,next;
Node(String s){state=s;}
}
public class UndoRedo{
static Node cur;
static void add(String s){
Node n=new Node(s);
if(cur!=null){cur.next=n;n.prev=cur;}
cur=n;
}
static void undo(){
if(cur!=null&&cur.prev!=null) cur=cur.prev;
System.out.println(cur.state);
}
static void redo(){
if(cur!=null&&cur.next!=null) cur=cur.next;
System.out.println(cur.state);
}
public static void main(String[] args){
add("a");
add("ab");
undo();
redo();
}
}