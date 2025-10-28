interface A{
void run();
}
interface B{
void msg();
}
class Multiple implements A,B{
public void run(){
System.out.println("run...");
}
public void msg(){
System.out.println("msg...");
}
public static void main(String[] args){
Multiple m=new Multiple();
m.run();
m.msg();
}
}

