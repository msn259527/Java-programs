class Extending extends Thread{
public void run(){
System.out.println("Thread is running...");
}
public static void main(String[] args){
Extending a=new Extending();
a.start();
}
}