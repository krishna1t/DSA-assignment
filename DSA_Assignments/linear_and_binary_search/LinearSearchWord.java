import java.util.*;
public class LinearSearchWord{
public static void main(String[] args){
String[] arr={"hello world","java code","search here"};
String target="code";
String res="Not Found";
for(String s:arr){
if(s.contains(target)){res=s;break;}
}
System.out.println(res);
}
}