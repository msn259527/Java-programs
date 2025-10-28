class parent{
public void run(){
System.out.println("run...");
}
}
class child1 extends parent{
public void msg1(){
System.out.println("msg1...");
}
}
class child2 extends parent{
public void msg2(){
System.out.println("msg2...");
}
}
class Hierarchy{
public static void main(String[] args){
child1 c1=new child1();
child2 c2=new child2();
c1.run();
c1.msg1();
c2.run();
c2.msg2();
}
}


