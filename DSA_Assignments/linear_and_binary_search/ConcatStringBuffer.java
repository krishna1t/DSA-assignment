import java.util.*;
public class ConcatStringBuffer{
public static void main(String[] args){
String[] arr={"a","b","c"};
StringBuffer sb=new StringBuffer();
for(String s:arr) sb.append(s);
System.out.println(sb.toString());
}
}