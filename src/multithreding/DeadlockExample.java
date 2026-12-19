package multithreding;


class Pen {
    public synchronized void writeWithPenAndPaper(Paper paper) {
        System.out.println(Thread.currentThread().getName() + " is using pen " + this + "and trying to use paper "+this);
        paper.finishWriting();
    }

    public synchronized void finishWriting() {
        System.out.println(Thread.currentThread().getName() + " finished using pen " + this);
    }
}

class Paper {
    public synchronized void writeWithPaperAndPen(Pen pen) {
        System.out.println(Thread.currentThread().getName() + " is using paper " + this + "and trying to use pen "  + this);
        pen.finishWriting();
    }

    public synchronized void finishWriting() {
        System.out.println(Thread.currentThread().getName() + " finished using paper " + this);
    }
}

class Task1 implements Runnable {
    private Pen pen;

    private Paper paper;

    public Task1(Pen pen, Paper paper) {
        this.pen = pen;
        this.paper = paper;
    }

    public void run() {
        pen.writeWithPenAndPaper(paper); //Thread1 locks pen and tries to lock paper
    }
}

class Task2 implements Runnable {
    private Pen pen;

    private Paper paper;

    public Task2(Pen pen, Paper paper) {
        this.pen = pen;
        this.paper = paper;
    }

    public void run() {
        synchronized (pen){
            paper.writeWithPaperAndPen(pen); //Thread2 locks pen and tries to lock paper
        }
    }
}



public class DeadlockExample {
    public static void main(String[] args) {
        Pen pen = new Pen();
        Paper paper = new Paper();

        Thread thread1 = new Thread(new Task1(pen, paper), "thread-1");
        Thread thread2 = new Thread(new Task2(pen, paper), "thread-2");

        thread1.start();
        thread2.start();
    }
}
