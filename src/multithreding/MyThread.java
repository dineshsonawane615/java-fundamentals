package multithreding;

public class MyThread extends Thread {

    private counter c1;

    public MyThread(counter c1) {
        this.c1 = c1;
    }
    @Override
    public void run() {
        for(int i=0;i<1000;i++){
            c1.increment();
        }
    }

//  ---------------------------------------------------------------
//    //setDaemon
//    @Override
//    public void run() {
//        while (true) {
//            System.out.println("Hello World");
//        }
//    }
//    public static void main(String[] args) throws InterruptedException {
//        MyThread t1 = new MyThread();
//        t1.setDaemon(true);
//        t1.start();
//        System.out.println("main done");
//    }


//  ---------------------------------------------------------------
//    //yeild
//    @Override
//    public void run() {
//        for (int i = 1; i <=5; i++) {}
//        System.out.println(Thread.currentThread().getName() + " is running");
//        Thread.yield();
//    }
//    public static void main(String[] args) throws InterruptedException {
//        MyThread t1 = new MyThread();
//        MyThread t2 = new MyThread();
//        t1.start();
//        t2.start();
//    }


//  ---------------------------------------------------------------
    // interrupt
//    @Override
//    public void run() {
//        try {
//            Thread.sleep(1000);
//            System.out.println("Thread is running......");
//        }  catch (InterruptedException e) {
//            System.out.println("Thread is interrupted..." + e);
//        }
//    }
//    public static void main(String[] args) throws InterruptedException {
//        MyThread t1 = new MyThread();
//        t1.start();
//        t1.interrupt();
//    }


//  ---------------------------------------------------------------
    // setPriority
//    public MyThread(String name) {
//        super(name);
//    }
//    @Override
//    public void run() {
//        for (int i=0;i<5;i++){
//            String a = "";
//            for (int j=0;j<10000;j++){
//                a += "a";
//            }
//            System.out.println(Thread.currentThread().getName()+" -priority: "+ Thread.currentThread().getPriority() + " -count: "+i);
//            try {
//                Thread.sleep(10);
//            }catch (Exception e){
//
//            }
//        }
//    }
//    public static void main(String[] args) {
//        MyThread l = new MyThread("Low Priority Thread");
//        MyThread m = new MyThread("Medium Priority Thread");
//        MyThread h = new MyThread("High Priority Thread");
//        l.setPriority(Thread.MIN_PRIORITY);
//        h.setPriority(Thread.MAX_PRIORITY);
//        m.setPriority(Thread.NORM_PRIORITY);
//        l.start();
//        m.start();
//        h.start();
//    }


//  ---------------------------------------------------------------
    //run(), start() ,Join(), sleep()
    //    @Override
//    public void run() {
//        System.out.println("Running ");
//        try {
//            Thread.sleep(2000);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
//    }
//    public static void main(String[] args) throws InterruptedException {
//        MyThread t1 = new MyThread();
//        System.out.println(t1.getState());
//        t1.start();
//        System.out.println(t1.getState());
//        Thread.sleep(100);
//        System.out.println(t1.getState());
//        t1.join();
//        System.out.println(t1.getState());
//
//      //System.out.println(Thread.currentThread().getState());
//    }
}
