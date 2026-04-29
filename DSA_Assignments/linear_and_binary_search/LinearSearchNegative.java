import java.util.*;
public class LinearSearchNegative{
public static void main(String[] args){
int[] arr={5,3,-2,7};
int res=-1;
for(int i=0;i<arr.length;i++){
if(arr[i]<0){res=i;break;}
}
System.out.println(res);
}
}