package com.onesignal;

import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicLong;

// Source file: SourceFile
class OSTaskController {
    static final String OS_PENDING_EXECUTOR;
    private final java.util.concurrent.atomic.AtomicLong lastTaskId;
    protected final com.onesignal.OSLogger logger;
    private java.util.concurrent.ExecutorService pendingTaskExecutor;
    private final java.util.concurrent.ConcurrentLinkedQueue taskQueueWaitingForInit;

    OSTaskController(com.onesignal.OSLogger p0) {
        super();
        ConcurrentLinkedQueue v0 = new ConcurrentLinkedQueue();
        this.taskQueueWaitingForInit = v0;
        AtomicLong v0 = new AtomicLong();
        this.lastTaskId = v0;
        this.logger = p0;
    }

    static void access$100(com.onesignal.OSTaskController p0, long p1) {
        p0.onTaskRan(p1, p2);
    }

    private void addTaskToQueue(com.onesignal.OSTaskController$PendingTaskRunnable p0) {
        long v0 = this.lastTaskId.incrementAndGet();
        OSTaskController$PendingTaskRunnable.access$002(p0, v0, v1);
        if (this.pendingTaskExecutor == 0) {
            StringBuilder v1 = new StringBuilder();
            v1.append("Adding a task to the pending queue with ID: ");
            long v2 = OSTaskController$PendingTaskRunnable.access$000(p0);
            v1.append(v2, v3);
            String v1 = v1.toString();
            this.logger.debug(v1);
            this.taskQueueWaitingForInit.add(p0);
        } else {
            boolean v0 = this.taskQueueWaitingForInit.isShutdown();
            if (v0 == 0) {
                StringBuilder v1 = new StringBuilder();
                v1.append("Executor is still running, add to the executor with ID: ");
                long v2 = OSTaskController$PendingTaskRunnable.access$000(p0);
                v1.append(v2, v3);
                String v1 = v1.toString();
                this.logger.debug(v1);
                try {
                    this.pendingTaskExecutor.submit(p0);
                }
                catch (RejectedExecutionException e) {
                    StringBuilder v2 = new StringBuilder();
                    v2.append("Executor is shutdown, running task manually with ID: ");
                    long v3 = OSTaskController$PendingTaskRunnable.access$000(p0);
                    v2.append(v3, v4);
                    String v2 = v2.toString();
                    this.logger.info(v2);
                    p0.run();
                    e.printStackTrace();
                }
            }
        }
    }

    private void onTaskRan(long p0) {
        long v0 = this.lastTaskId.get();
        if (Double.compare(v0, p0) == 0) {
            OneSignal.Log(OneSignal$LOG_LEVEL.INFO, "Last Pending Task has ran, shutting down");
            this.pendingTaskExecutor.shutdown();
        }
    }

    void addTaskToQueue(Runnable p0) {
        OSTaskController$PendingTaskRunnable v0 = new OSTaskController$PendingTaskRunnable(this, p0);
        this.addTaskToQueue(v0);
    }

    // Signature: ()Ljava/util/concurrent/ConcurrentLinkedQueue<Ljava/lang/Runnable;>;
    java.util.concurrent.ConcurrentLinkedQueue getTaskQueueWaitingForInit() {
        return this.taskQueueWaitingForInit;
    }

    boolean shouldRunTaskThroughQueue() {
        Thread v0 = Thread.currentThread();
        String v0 = v0.getName();
        boolean v0 = v0.contains("OS_PENDING_EXECUTOR_");
        if (v0 != 0) {
            return 0;
        }
        boolean v0 = OneSignal.isInitDone();
        if (v0 != 0) {
            if (this.pendingTaskExecutor == 0) {
                return 0;
            }
        }
        boolean v0 = OneSignal.isInitDone();
        if (v0 == 0) {
            if (this.pendingTaskExecutor == 0) {
                return 1;
            }
        }
        boolean v0 = this.pendingTaskExecutor.isShutdown();
        return (v0 ^ 1);
    }

    void shutdownNow() {
        if (this.pendingTaskExecutor != 0) {
            this.pendingTaskExecutor.shutdownNow();
        }
    }

    void startPendingTasks() {
        StringBuilder v1 = new StringBuilder();
        v1.append("startPendingTasks with task queue quantity: ");
        int v2 = this.taskQueueWaitingForInit.size();
        v1.append(v2);
        String v1 = v1.toString();
        OneSignal.Log(OneSignal$LOG_LEVEL.DEBUG, v1);
        boolean v0 = this.taskQueueWaitingForInit.isEmpty();
        if (v0 == 0) {
            OSTaskController$1 v0 = new OSTaskController$1(this);
            ExecutorService v0 = Executors.newSingleThreadExecutor(v0);
            this.pendingTaskExecutor = v0;
            boolean v0 = this.taskQueueWaitingForInit.isEmpty();
            if (v0 == 0) {
                Object v1 = this.taskQueueWaitingForInit.poll();
                this.pendingTaskExecutor.submit(((Runnable) v1));
                // loop back -> :goto_2f
            }
        }
    }

    // === Inner / Anonymous Class: OSTaskController$1 ===
    // Source file: SourceFile
    class OSTaskController$1 implements java.util.concurrent.ThreadFactory {
        final com.onesignal.OSTaskController this$0;

        OSTaskController$1(com.onesignal.OSTaskController p0) {
            this.this$0 = p0;
            super();
        }

        public Thread newThread(Runnable p0) {
            Thread v0 = new Thread(p0);
            StringBuilder p0 = new StringBuilder();
            p0.append("OS_PENDING_EXECUTOR_");
            long v1 = v0.getId();
            p0.append(v1, v2);
            String p0 = p0.toString();
            v0.setName(p0);
            return v0;
        }

    }

    // === Inner / Anonymous Class: OSTaskController$PendingTaskRunnable ===
    // Source file: SourceFile
    class OSTaskController$PendingTaskRunnable implements Runnable {
        private com.onesignal.OSTaskController controller;
        private Runnable innerTask;
        private long taskId;

        OSTaskController$PendingTaskRunnable(com.onesignal.OSTaskController p0, Runnable p1) {
            super();
            this.controller = p0;
            this.innerTask = p1;
        }

        static long access$000(com.onesignal.OSTaskController$PendingTaskRunnable p0) {
            return p0.taskId;
        }

        static long access$002(com.onesignal.OSTaskController$PendingTaskRunnable p0, long p1) {
            p0.taskId = p1;
            return p1;
        }

        public void run() {
            this.innerTask.run();
            OSTaskController.access$100(this.controller, this.taskId, v2);
        }

        public String toString() {
            StringBuilder v0 = new StringBuilder();
            v0.append("PendingTaskRunnable{innerTask=");
            v0.append(this.innerTask);
            v0.append(", taskId=");
            v0.append(this.taskId, v2);
            v0.append(125);
            String v0 = v0.toString();
            return v0;
        }

    }
}
