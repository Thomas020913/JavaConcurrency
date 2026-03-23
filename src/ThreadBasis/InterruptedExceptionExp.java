package ThreadBasis;

import java.util.concurrent.TimeUnit;

/**
 * 当线程处于 sleep()/wait()/join() 等阻塞状态时，调用 thread.interrupt() 会触发 InterruptedException；
 * 抛出 InterruptedException 的同时，JVM 会自动清除该线程的中断标记（所以 Thread.currentThread().isInterrupted() 返回 false）；
 */
public class InterruptedExceptionExp {
    public static void testInterreption(){
        class TestThread1 extends Thread {
            @Override
            public void run() {
                try {
                    Thread.sleep(20000);
                    System.out.println("Thread run");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    System.out.println("进程休眠失败，打断状态isInterrupted值为:"+Thread.currentThread().isInterrupted());
                }
            }
        }
        Thread thread1 = new TestThread1();
        thread1.start();
        try {
            TimeUnit.SECONDS.sleep(2);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        thread1.interrupt();
    }
}