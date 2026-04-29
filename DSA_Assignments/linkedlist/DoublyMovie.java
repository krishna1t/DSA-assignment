class Node{
String title,dir;
int year;
double rating;
Node prev,next;
Node(String t,String d,int y,double r){
title=t;dir=d;year=y;rating=r;
}
}
public class DoublyMovie{
static Node head;
static void add(String t,String d,int y,double r){
Node n=new Node(t,d,y,r);
if(head!=null){head.prev=n;n.next=head;}
head=n;
}
static void display(){
Node t=head;
while(t!=null){
System.out.println(t.title+" "+t.rating);
t=t.next;
}
}
public static void main(String[] args){
add("M1","D1",2000,4.5);
add("M2","D2",2005,4.0);
display();
}
}