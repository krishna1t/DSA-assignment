class Node{
int id;
Node next;
Node(int i){id=i;}
}
public class SocialMedia{
static Node head;
static void add(int i){
Node n=new Node(i);
n.next=head;
head=n;
}
static void display(){
Node t=head;
while(t!=null){System.out.println(t.id);t=t.next;}
}
public static void main(String[] args){
add(1);
add(2);
display();
}
}