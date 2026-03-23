package ThreadBasis;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public class ThreadCreate {
    // 3种线程创造方式
    // 实现接口比直接继承Thread要好，因为Java不支持多继承，继承Thread后就不能继承别的父类，可扩展性差且耦合性强，不如实现多个接口来解耦（任务逻辑与线程本身分离）

    // 1. 实现runnable 接口
    /**
     * (1)通过MyRunnable实现Runnable
     * (2)重写run方法
     * (3)创建实例task，传到Thread类中
     */
    public static void RunnableImpl() {
        class MyRunnable implements Runnable{
            @Override
            public void run() {
                System.out.println("用Runnable实现线程");
            }
        }
        Runnable task = new MyRunnable();

        Thread thread = new Thread(task);

        thread.start();
    }

    // 2. 实现callable 接口
    /**
     * callable可以有返回值，返回值通过FutureTask封装
     */
    public static void CallableImpl() throws ExecutionException, InterruptedException {
        class MyCallable implements Callable<Integer>{
            public Integer call(){
                return  123;
            }
        }
        Callable mc = new MyCallable();
        FutureTask<Integer> ft = new FutureTask<>(mc);
        Thread thread = new Thread(ft);
        thread.start();
        System.out.println("Callable运行中。返回值："+ft.get().toString());
    }

    // 3. 继承thread类
    public static void ThreadExtend(){
        class MyThread extends Thread{
            public void run(){
                System.out.println("继承Thread的Thread运行中");
            }
        }
        Thread thread = new MyThread();
        thread.start();
    }
}
