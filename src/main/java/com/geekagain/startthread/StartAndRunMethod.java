package com.geekagain.startthread;

/**
 * 对比直接调用 run() 与调用 start()，以及给线程提供任务的两种写法。
 *
 * @author 邱润泽 bullock
 */
public class StartAndRunMethod {

    public static void main(String[] args) throws InterruptedException {
        PrintNameTask task = new PrintNameTask();

        System.out.println("1. 直接调用任务的 run()");
        // 主线程自己执行 task.run()，所以打印 main。
        task.run();

        System.out.println("2. 把 Runnable 任务交给新线程");
        Thread runnableThread = new Thread(task, "Runnable-thread");
        // 新线程执行 Thread.run()，再由 Thread.run() 调用 task.run()。
        runnableThread.start();
        // 等这个线程执行完，再开始下一段，方便对照输出。
        runnableThread.join();

        System.out.println("3. 启动继承 Thread 的新线程");
        Thread subclassThread = new PrintNameThread();
        // 新线程执行子类重写后的 run()。
        subclassThread.start();
    }

    // 写法一：实现 Runnable 接口，把任务代码写在这个类的 run() 里。
    private static class PrintNameTask implements Runnable {
        @Override
        public void run() {
            System.out.println(Thread.currentThread().getName());
        }
    }

    // 写法二：继承 Thread 类，把任务代码写在子类重写的 run() 里。
    private static class PrintNameThread extends Thread {
        PrintNameThread() {
            super("Subclass-thread");
        }

        @Override
        public void run() {
            System.out.println(Thread.currentThread().getName());
        }
    }
}
