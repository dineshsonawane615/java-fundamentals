package multithreding;

public class Test {
    public static void main(String[] args) {

        counter c1 = new counter();
        MyThread t1 = new MyThread(c1);
        MyThread t2 = new MyThread(c1);
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        }catch (Exception e){

        }
        System.out.println(c1.getCount());

// //       System.out.println("Hello World");
// //       System.out.println("Thread Name: "+Thread.currentThread().getName());
//
//        world World = new world();
// //       Thread thread1 = new Thread(World);  //New
// //       thread1.start();    //Runnable
//        World.start();
//
//        for (; ; ) {
//            System.out.println("Hello ");
//        }
    }
}

// Multitasking : Multiple processes/applications are handled by the operating system.
// Multithreading : Multithreading is the process of executing multiple threads concurrently within a program.
// Program : A program is a set of instructions stored on your computer.
// Process : When you start the program, it becomes a process.
// Thread : A thread is a unit of execution inside a process.

    //Process = running application
    //Thread = execution unit inside that application

// Context Switching : The CPU may stop executing Thread 1 and switch to Thread 2.
//                     The system must preserve enough information about the current thread so that it can resume later.
// Every Java application starts with at least one thread : Main Thread



