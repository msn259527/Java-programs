interface A{
void run();
}
interface B{
void bike();
}
class Interface implements A,B{
public void run(){
System.out.println("run");
}
public void bike(){
System.out.println("bike");
}
public static void main(String[] args){
Interface a=new Interface();
a.run();
a.bike();
}
}

