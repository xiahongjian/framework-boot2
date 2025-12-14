package fun.holdon.framework.boot2.commons;

import com.alibaba.ttl.threadpool.TtlExecutors;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicLong;

public abstract class ThreadPoolUtils {
    private static final Thread.UncaughtExceptionHandler DEFAULT_EXCEPTION_HANDLER = new LogExceptionHandler();
    public static final int DEFAULT_CORE_POOL_SIZE = 8;
    public static final int DEFAULT_MAX_POOL_SIZE = 20;
    public static final int DEFAULT_KEEP_ALIVE_TIME = 5 * 60;
    public static final int DEFAULT_QUEUE_CAPACITY = 1024;
    private static final String DEFAULT_THREAD_NAME_FORMAT = "biz-pool-%d";


    private static final ExecutorService defaultThreadPool = TtlExecutors.getTtlExecutorService(new ThreadPoolExecutor(
            DEFAULT_CORE_POOL_SIZE,
            DEFAULT_MAX_POOL_SIZE,
            DEFAULT_KEEP_ALIVE_TIME,
            TimeUnit.SECONDS,
            new LinkedBlockingQueue<>(DEFAULT_QUEUE_CAPACITY),
            createThreadFactory(null, DEFAULT_EXCEPTION_HANDLER),
            new ThreadPoolExecutor.CallerRunsPolicy()
    ));

    public static void doTask(Runnable runnable) {
        defaultThreadPool.execute(runnable);
    }

    public static <V> Future<V> submitTask(Callable<V> callable) {
        return defaultThreadPool.submit(callable);
    }

    public static ExecutorService createThreadPool(String namePrefix,
                                                      int corePoolSize,
                                                      int maximumPoolSize,
                                                      int keepAliveTime,
                                                      TimeUnit timeUnit,
                                                      BlockingQueue<Runnable> queue,
                                                      RejectedExecutionHandler rejectedExecutionHandler) {
        return new ThreadPoolExecutor(corePoolSize, maximumPoolSize, keepAliveTime, timeUnit, queue,
                createThreadFactory(namePrefix + "-%d", DEFAULT_EXCEPTION_HANDLER), rejectedExecutionHandler);
    }

    public static ExecutorService createThreadPool(String namePrefix, int corePoolSize, int maximumPoolSize) {
        return new ThreadPoolExecutor(corePoolSize, maximumPoolSize, DEFAULT_KEEP_ALIVE_TIME, TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(DEFAULT_QUEUE_CAPACITY), createThreadFactory(namePrefix + "-%d",
                DEFAULT_EXCEPTION_HANDLER), new ThreadPoolExecutor.AbortPolicy());
    }



    private static ThreadFactory createThreadFactory(String nameFormat, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        return new ThreadFactory() {
            private AtomicLong count = new AtomicLong(0);
            @Override
            public Thread newThread(Runnable r) {
                Thread thread = Executors.defaultThreadFactory().newThread(r);
                if (nameFormat != null) {
                    thread.setName(String.format(nameFormat, count.getAndIncrement()));
                } else {
                    thread.setName(String.format(DEFAULT_THREAD_NAME_FORMAT, count.getAndIncrement()));
                }
                if (uncaughtExceptionHandler != null) {
                    thread.setUncaughtExceptionHandler(uncaughtExceptionHandler);
                }
                return thread;
            }
        };
    }

    @Slf4j
    private static class LogExceptionHandler implements Thread.UncaughtExceptionHandler {
        @Override
        public void uncaughtException(Thread t, Throwable e) {
            log.error("Failed to execute task, thread name: [{}], message: {}", t.getName(), e.getMessage(), e);
        }
    }
}
