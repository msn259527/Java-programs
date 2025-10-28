class AriEx{
public static void main(String[] args){
try{
int num=10/0;
}
catch(ArithmeticException e){
System.out.println(e);
}
finally{
System.out.println("always executed");
}
}
}