class MyThread extends Thread{
    public void run() {
        System.out.println("Thread is running using Thread class");
    }
    public static void main(String [] args) {
        MyThread t1 = new MyThread();
        System.out.println("After Creation: " + t1.getState());
        t1.start();   //Starts a new thread
        System.out.println("After Start: " + t1.getState());
        try {
            Thread.sleep(5000);
            System.out.println("During sleep : " + t1.getState());
            t1.join();
            System.out.println("After Completion : " + t1.getState());
        }catch(InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
