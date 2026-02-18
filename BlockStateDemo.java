class BlockStateDemo  {

synchronized void test() {
    try {
        Thread.sleep(3000);
    } catch (InterruptedException e) {
        throw new RuntimeException(e);
    }
}
    public static void main(String[] args) throws Exception{
    final BlockStateDemo obj = new BlockStateDemo();
    Thread t1 = new Thread(()-> obj.test());
    Thread t2 = new Thread(()-> obj.test());
    t1.start();
    Thread.sleep(100);
        System.out.println("State of t1 : " + t1.getState());
    t2.start();
    Thread.sleep(100);
       System.out.println("State of t2 : " + t2.getState());
}
}
