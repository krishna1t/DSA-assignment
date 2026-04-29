import java.util.*;
public class WordSearch{
static int[] dx={-1,-1,-1,0,0,1,1,1};
static int[] dy={-1,0,1,-1,1,-1,0,1};
static boolean dfs(char[][] g,String w,int i,int j,int k,boolean[][] v){
if(k==w.length()) return true;
if(i<0||j<0||i>=g.length||j>=g[0].length||v[i][j]||g[i][j]!=w.charAt(k)) return false;
v[i][j]=true;
for(int d=0;d<8;d++){
if(dfs(g,w,i+dx[d],j+dy[d],k+1,v)) return true;
}
v[i][j]=false;
return false;
}
public static void main(String[] args){
char[][] g={{'C','A','T','S'},{'O','R','E','A'},{'D','E','A','M'},{'E','L','L','S'}};
String w="DREAM";
boolean[][] v=new boolean[4][4];
boolean found=false;
for(int i=0;i<4;i++){
for(int j=0;j<4;j++){
if(dfs(g,w,i,j,0,v)) found=true;
}
}
System.out.println(found);
}
}