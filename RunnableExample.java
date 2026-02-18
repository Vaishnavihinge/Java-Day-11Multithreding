class MyRunnable implements Runnable {
    public void run() {
        System.out.println("Tread is running using Runnable Interface");
    }
}
public class RunnableExample{
    public static void main(String[] args) {
       MyRunnable obj = new MyRunnable();
        Thread t1 = new Thread(obj);
        t1.start();
    }
}
