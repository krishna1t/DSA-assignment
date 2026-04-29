class Node{
int roll,age;
String name,grade;
Node next;
Node(int r,String n,int a,String g){
roll=r;name=n;age=a;grade=g;
}
}
public class SinglyStudent{
static Node head;
static void add(int r,String n,int a,String g){
Node t=new Node(r,n,a,g);
t.next=head;
head=t;
}
static void display(){
Node t=head;
while(t!=null){
System.out.println(t.roll+" "+t.name+" "+t.age+" "+t.grade);
t=t.next;
}
}
public static void main(String[] args){
add(1,"A",20,"A");
add(2,"B",21,"B");
display();
}
}