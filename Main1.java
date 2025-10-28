import java.util.StringTokenizer;
class Main1{
public static void main(String[] args){
String str="My,name,is,Saif";
StringTokenizer s=new StringTokenizer(str,",");
System.out.println("no of tokens:"+s.countTokens());
while(s.hasMoreElements()){
System.out.println("Elements are:"+s.nextElement());
}
}
}