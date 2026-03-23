package ThreadBasis;

import java.util.concurrent.TimeUnit;

/**
 * ThreadLocal 核心作用
 * 核心功能：为每个线程创建独立的变量副本，实现线程级数据隔离——线程 A 存的变量，线程 B 看不到、改不了，天然线程安全（无需加锁）。
 * 核心场景：存储线程私有数据（如用户登录信息、数据库连接、计时上下文等），避免多线程共享变量导致的混乱。
 * 核心特性：set() 存当前线程的专属值，get() 取当前线程的专属值，不同线程的操作互不干扰。
 * 一句话总结
 * ThreadLocal 就是给每个线程配一个「私有储物柜」，线程只操作自己柜子里的变量，彻底隔绝线程间的数据干扰。
 *
 * 下面这个例子，通过threadLocal，获取【打印一段代码】所需要的运行时间
 */
public class ThreadLocalBasis {
    public static void test() throws InterruptedException {
        class PrintTime {
            // 这里创建了一个ThreadLocal对象，叫做TIME_THREADLOCAL_OBJECT
            private static final ThreadLocal<Long> TIME_THREADLOCAL_OBJECT = new ThreadLocal<>();

            //private static final ThreadLocal<Object> another_threadlocal_object = new ThreadLocal<>();

            public static final void begin(){
                // set方法只需要传value值，无需传key，是因为TIME_THREADLOCAL_OBJECT对象会作为key
                TIME_THREADLOCAL_OBJECT.set(System.currentTimeMillis());
            }

            public static final long end(){
                // get方法无需传key，是因为TIME_THREADLOCAL_OBJECT对象会作为key
                return System.currentTimeMillis()-TIME_THREADLOCAL_OBJECT.get();
            }
        }
        PrintTime.begin();
        TimeUnit.SECONDS.sleep(2);
        long time = PrintTime.end();
        System.out.println("通过threadLocal，不指定打印内容，获取【打印一段代码】所需要的运行时间" + time + "毫秒");
    }
}