class Overriding{
void run(){
System.out.println("run");
}
}
class Child extends Overriding{
void run(){
System.out.println("run override");
}
public static void main(String[] args){
Child a=new Child();
a.run();
}
}