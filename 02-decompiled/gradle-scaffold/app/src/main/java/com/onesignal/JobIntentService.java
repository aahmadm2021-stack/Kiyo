package com.onesignal;

import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.IBinder;
import android.os.PowerManager;
import androidx.core.app.h;
import androidx.core.app.i;
import androidx.core.app.j;
import java.util.ArrayList;
import java.util.HashMap;

// Source file: SourceFile
abstract class JobIntentService extends android.app.Service {
    static final boolean DEBUG;
    static final String TAG;
    static final java.util.HashMap sClassWorkEnqueuer;
    static final Object sLock;
    final java.util.ArrayList mCompatQueue;
    com.onesignal.JobIntentService$WorkEnqueuer mCompatWorkEnqueuer;
    com.onesignal.JobIntentService$CommandProcessor mCurProcessor;
    boolean mDestroyed;
    boolean mInterruptIfStopped;
    com.onesignal.JobIntentService$CompatJobEngine mJobImpl;
    boolean mStopped;

    static {
        Object v0 = new Object();
        JobIntentService.sLock = v0;
        HashMap v0 = new HashMap();
        JobIntentService.sClassWorkEnqueuer = v0;
    }

    public JobIntentService() {
        super();
        this.mInterruptIfStopped = 0;
        this.mStopped = 0;
        this.mDestroyed = 0;
        ArrayList v0 = new ArrayList();
        this.mCompatQueue = v0;
    }

    public static void enqueueWork(android.content.Context p0, android.content.ComponentName p1, int p2, android.content.Intent p3, boolean p4) {
        if (p3 != 0) {
            synchronized (JobIntentService.sLock) {
                try {
                    JobIntentService$WorkEnqueuer v2 = JobIntentService.getWorkEnqueuer(p0, p1, 1, p2, p4);
                    v2.ensureJobId(p2);
                }
                try {
                    v2.enqueueWork(p3);
                }
                catch (IllegalStateException e) {
                    if (p4 != 0) {
                        try {
                            JobIntentService$WorkEnqueuer p0 = JobIntentService.getWorkEnqueuer(p0, p1, 1, p2, 0);
                            p0.enqueueWork(p3);
                            return;
                        }
                        throw e;
                        catch (Throwable e) {
                            catch (Throwable e) {
                                catch (Throwable e) {
                                }
                            }
                            throw e;
                            IllegalArgumentException p0 = new IllegalArgumentException("work must not be null");
                            throw p0;
                        }
                    }
                }
            }
        }
    }

    public static void enqueueWork(android.content.Context p0, Class p1, int p2, android.content.Intent p3, boolean p4) {
        ComponentName v0 = new ComponentName(p0, p1);
        JobIntentService.enqueueWork(p0, v0, p2, p3, p4);
    }

    static com.onesignal.JobIntentService$WorkEnqueuer getWorkEnqueuer(android.content.Context p0, android.content.ComponentName p1, boolean p2, int p3, boolean p4) {
        JobIntentService$ComponentNameWithWakeful v0 = new JobIntentService$ComponentNameWithWakeful(p1, p4);
        Object v2 = JobIntentService.sClassWorkEnqueuer.get(v0);
        if (((JobIntentService$WorkEnqueuer) v2) == 0) {
            if (Build$VERSION.SDK_INT >= 26) {
                if (p4 == 0) {
                    if (p2 != 0) {
                        JobIntentService$JobWorkEnqueuer p2 = new JobIntentService$JobWorkEnqueuer(p0, p1, p3);
                    } else {
                        IllegalArgumentException p0 = new IllegalArgumentException("Can't be here without a job id");
                        throw p0;
                        JobIntentService$CompatWorkEnqueuer p2 = new JobIntentService$CompatWorkEnqueuer(p0, "Can't be here without a job id");
                    }
                    JobIntentService.sClassWorkEnqueuer.put(v0, p2);
                    return p2;
                }
            }
        }
    }

    com.onesignal.JobIntentService$GenericWorkItem dequeueWork() {
        if (this.mJobImpl != 0) {
            JobIntentService$GenericWorkItem v0 = this.mJobImpl.dequeueWork();
            if (v0 != 0) {
                return v0;
            }
        }
        synchronized (this.mCompatQueue) {
            try {
                int v1 = this.mCompatQueue.size();
                if (v1 > 0) {
                    Object v1 = this.mCompatQueue.remove(0);
                    return ((JobIntentService$GenericWorkItem) v1);
                }
            }
            return 0;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    boolean doStopCurrentWork() {
        if (this.mCurProcessor != 0) {
            this.mCurProcessor.cancel(this.mInterruptIfStopped);
        }
        this.mStopped = 1;
        boolean v0 = this.onStopCurrentWork();
        return v0;
    }

    void ensureProcessorRunningLocked(boolean p0) {
        if (this.mCurProcessor == 0) {
            JobIntentService$CommandProcessor v0 = new JobIntentService$CommandProcessor(this);
            this.mCurProcessor = v0;
            if (this.mCompatWorkEnqueuer != 0) {
                if (p0 != 0) {
                    this.mCompatWorkEnqueuer.serviceProcessingStarted();
                }
            }
            this.mCurProcessor.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[][0]);
        }
    }

    public boolean isStopped() {
        return this.mStopped;
    }

    public android.os.IBinder onBind(android.content.Intent p0) {
        if (this.mJobImpl != 0) {
            IBinder p0 = this.mJobImpl.compatGetBinder();
            return p0;
        }
        return 0;
    }

    public void onCreate() {
        this.onCreate();
        if (Build$VERSION.SDK_INT >= 26) {
            JobIntentService$JobServiceEngineImpl v0 = new JobIntentService$JobServiceEngineImpl(this);
            this.mJobImpl = v0;
            this.mCompatWorkEnqueuer = 0;
        }
        Class v1 = this.getClass();
        ComponentName v0 = new ComponentName(this, v1);
        JobIntentService$WorkEnqueuer v0 = JobIntentService.getWorkEnqueuer(this, v0, 0, 0, 1);
        this.mCompatWorkEnqueuer = v0;
    }

    public void onDestroy() {
        this.onDestroy();
        this.doStopCurrentWork();
        synchronized (this.mCompatQueue) {
            try {
                this.mDestroyed = 1;
                this.mCompatWorkEnqueuer.serviceProcessingFinished();
            }
            return;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    protected abstract void onHandleWork(android.content.Intent p0);

    public int onStartCommand(android.content.Intent p0, int p1, int p2) {
        this.mCompatWorkEnqueuer.serviceStartReceived();
        synchronized (this.mCompatQueue) {
            try {
                if (p0 != 0) {
                } else {
                    Intent p0 = new Intent();
                }
                JobIntentService$CompatWorkItem v1 = new JobIntentService$CompatWorkItem(this, p0, p2);
                this.mCompatQueue.add(v1);
                this.ensureProcessorRunningLocked(1);
            }
            return 3;
            catch (Throwable e) {
            }
        }
        throw e;
    }

    public boolean onStopCurrentWork() {
        return 1;
    }

    void processorFinished() {
        if (this.mCompatQueue != 0) {
            synchronized (this.mCompatQueue) {
                try {
                    this.mCurProcessor = 0;
                    if (this.mCompatQueue != 0) {
                        int v1 = this.mCompatQueue.size();
                        if (v1 > 0) {
                            this.ensureProcessorRunningLocked(0);
                        } else {
                            if (this.mDestroyed == 0) {
                                this.mCompatWorkEnqueuer.serviceProcessingFinished();
                            }
                        }
                        catch (Throwable e) {
                        }
                    }
                    throw e;
                }
            }
        }
    }

    public void setInterruptIfStopped(boolean p0) {
        this.mInterruptIfStopped = p0;
    }

    // === Inner / Anonymous Class: JobIntentService$CommandProcessor ===
    // Source file: SourceFile
    // Generic Signature: Landroid/os/AsyncTask<Ljava/lang/Void;Ljava/lang/Void;Ljava/lang/Void;>;
    final class JobIntentService$CommandProcessor extends android.os.AsyncTask {
        final com.onesignal.JobIntentService this$0;

        JobIntentService$CommandProcessor(com.onesignal.JobIntentService p0) {
            this.this$0 = p0;
            super();
        }

        protected Object doInBackground(Object[] p0) {
            Void p0 = this.doInBackground(((Void[]) p0));
            return p0;
        }

        protected Void doInBackground(Void[] p0) {
            JobIntentService$GenericWorkItem p0 = this.this$0.dequeueWork();
            if (p0 != 0) {
                Intent v1 = p0.getIntent();
                this.this$0.onHandleWork(v1);
                p0.complete();
                // loop back -> :goto_0
            }
            return 0;
        }

        protected void onCancelled(Object p0) {
            this.onCancelled(((Void) p0));
        }

        protected void onCancelled(Void p0) {
            this.this$0.processorFinished();
        }

        protected void onPostExecute(Object p0) {
            this.onPostExecute(((Void) p0));
        }

        protected void onPostExecute(Void p0) {
            this.this$0.processorFinished();
        }

    }

    // === Inner / Anonymous Class: JobIntentService$CompatJobEngine ===
    // Source file: SourceFile
    abstract interface JobIntentService$CompatJobEngine {
        public abstract android.os.IBinder compatGetBinder();

        public abstract com.onesignal.JobIntentService$GenericWorkItem dequeueWork();

    }

    // === Inner / Anonymous Class: JobIntentService$CompatWorkEnqueuer ===
    // Source file: SourceFile
    final class JobIntentService$CompatWorkEnqueuer extends com.onesignal.JobIntentService$WorkEnqueuer {
        private final android.content.Context mContext;
        private final android.os.PowerManager$WakeLock mLaunchWakeLock;
        boolean mLaunchingService;
        private final android.os.PowerManager$WakeLock mRunWakeLock;
        boolean mServiceProcessing;

        JobIntentService$CompatWorkEnqueuer(android.content.Context p0, android.content.ComponentName p1) {
            super(p1);
            Context v0 = p0.getApplicationContext();
            this.mContext = v0;
            Object p0 = p0.getSystemService("power");
            StringBuilder v0 = new StringBuilder();
            String v1 = p1.getClassName();
            v0.append(v1);
            v0.append(":launch");
            String v0 = v0.toString();
            PowerManager$WakeLock v0 = ((PowerManager) p0).newWakeLock(1, v0);
            this.mLaunchWakeLock = v0;
            v0.setReferenceCounted(0);
            StringBuilder v0 = new StringBuilder();
            String p1 = p1.getClassName();
            v0.append(p1);
            v0.append(":run");
            String p1 = v0.toString();
            PowerManager$WakeLock p0 = ((PowerManager) p0).newWakeLock(1, p1);
            this.mRunWakeLock = p0;
            p0.setReferenceCounted(0);
        }

        void enqueueWork(android.content.Intent p0) {
            Intent v0 = new Intent(p0);
            v0.setComponent(this.mComponentName);
            ComponentName p0 = this.mContext.startService(v0);
            if (p0 != 0) {
                synchronized (this) {
                    try {
                        if (this.mLaunchingService == 0) {
                            this.mLaunchingService = 1;
                            if (this.mServiceProcessing == 0) {
                                this.mLaunchWakeLock.acquire(60000, v1);
                            }
                        }
                    }
                    catch (Throwable e) {
                    }
                }
                throw e;
            }
        }

        public void serviceProcessingFinished() {
            synchronized (this) {
                try {
                    if (this.mServiceProcessing != 0) {
                        if (this.mLaunchingService != 0) {
                            this.mLaunchWakeLock.acquire(60000, v2);
                        }
                        this.mServiceProcessing = 0;
                        this.mRunWakeLock.release();
                    }
                }
                return;
                catch (Throwable e) {
                }
            }
            throw e;
        }

        public void serviceProcessingStarted() {
            synchronized (this) {
                try {
                    if (this.mServiceProcessing == 0) {
                        this.mServiceProcessing = 1;
                        this.mRunWakeLock.acquire(600000, v2);
                        this.mLaunchWakeLock.release();
                    }
                }
                return;
                catch (Throwable e) {
                }
            }
            throw e;
        }

        public void serviceStartReceived() {
            synchronized (this) {
                try {
                    this.mLaunchingService = 0;
                }
                return;
                catch (Throwable e) {
                }
            }
            throw e;
        }

    }

    // === Inner / Anonymous Class: JobIntentService$CompatWorkItem ===
    // Source file: SourceFile
    final class JobIntentService$CompatWorkItem implements com.onesignal.JobIntentService$GenericWorkItem {
        final android.content.Intent mIntent;
        final int mStartId;
        final com.onesignal.JobIntentService this$0;

        JobIntentService$CompatWorkItem(com.onesignal.JobIntentService p0, android.content.Intent p1, int p2) {
            this.this$0 = p0;
            super();
            this.mIntent = p1;
            this.mStartId = p2;
        }

        public void complete() {
            this.this$0.stopSelf(this.mStartId);
        }

        public android.content.Intent getIntent() {
            return this.mIntent;
        }

    }

    // === Inner / Anonymous Class: JobIntentService$ComponentNameWithWakeful ===
    // Source file: SourceFile
    class JobIntentService$ComponentNameWithWakeful {
        private android.content.ComponentName componentName;
        private boolean useWakefulService;

        JobIntentService$ComponentNameWithWakeful(android.content.ComponentName p0, boolean p1) {
            super();
            this.componentName = p0;
            this.useWakefulService = p1;
        }

    }

    // === Inner / Anonymous Class: JobIntentService$GenericWorkItem ===
    // Source file: SourceFile
    abstract interface JobIntentService$GenericWorkItem {
        public abstract void complete();

        public abstract android.content.Intent getIntent();

    }

    // === Inner / Anonymous Class: JobIntentService$JobServiceEngineImpl ===
    // Source file: SourceFile
    final class JobIntentService$JobServiceEngineImpl extends android.app.job.JobServiceEngine implements com.onesignal.JobIntentService$CompatJobEngine {
        static final boolean DEBUG;
        static final String TAG;
        final Object mLock;
        android.app.job.JobParameters mParams;
        final com.onesignal.JobIntentService mService;

        JobIntentService$JobServiceEngineImpl(com.onesignal.JobIntentService p0) {
            super(p0);
            Object v0 = new Object();
            this.mLock = v0;
            this.mService = p0;
        }

        public android.os.IBinder compatGetBinder() {
            IBinder v0 = b.a(this);
            return v0;
        }

        public com.onesignal.JobIntentService$GenericWorkItem dequeueWork() {
            synchronized (this.mLock) {
                try {
                    if (this.mParams == 0) {
                    }
                    return 0;
                }
                try {
                    JobWorkItem v1 = h.a(this.mParams);
                }
                try {
                }
            }
            if (v1 != 0) {
                Intent v0 = i.a(v1);
                ClassLoader v2 = this.mService.getClassLoader();
                v0.setExtrasClassLoader(v2);
                JobIntentService$JobServiceEngineImpl$WrapperWorkItem v0 = new JobIntentService$JobServiceEngineImpl$WrapperWorkItem(this, v1);
                return v0;
            }
            return v2;
            catch (SecurityException e) {
                try {
                }
                return v2;
                catch (Throwable e) {
                    catch (Throwable e) {
                        catch (Throwable e) {
                            catch (Throwable e) {
                            }
                        }
                        throw e;
                    }
                }
            }
        }

        public boolean onStartJob(android.app.job.JobParameters p0) {
            this.mParams = p0;
            this.mService.ensureProcessorRunningLocked(0);
            return 1;
        }

        public boolean onStopJob(android.app.job.JobParameters p0) {
            boolean p0 = this.mService.doStopCurrentWork();
            synchronized (this.mLock) {
                try {
                    this.mParams = 0;
                }
                return p0;
                catch (Throwable e) {
                }
            }
            throw e;
        }

    }

    // === Inner / Anonymous Class: JobIntentService$JobServiceEngineImpl$WrapperWorkItem ===
    // Source file: SourceFile
    final class JobIntentService$JobServiceEngineImpl$WrapperWorkItem implements com.onesignal.JobIntentService$GenericWorkItem {
        final android.app.job.JobWorkItem mJobWork;
        final com.onesignal.JobIntentService$JobServiceEngineImpl this$0;

        JobIntentService$JobServiceEngineImpl$WrapperWorkItem(com.onesignal.JobIntentService$JobServiceEngineImpl p0, android.app.job.JobWorkItem p1) {
            this.this$0 = p0;
            super();
            this.mJobWork = p1;
        }

        public void complete() {
            synchronized (this.this$0.mLock) {
                try {
                }
                if (this.this$0.mParams != 0) {
                    try {
                        j.a(this.this$0.mParams, this.mJobWork);
                    }
                }
                catch (SecurityException e) {
                    catch (IllegalArgumentException e) {
                        try {
                        }
                        return;
                        catch (Throwable e) {
                            catch (Throwable e) {
                                catch (Throwable e) {
                                }
                            }
                            throw e;
                        }
                    }
                }
            }
        }

        public android.content.Intent getIntent() {
            Intent v0 = i.a(this.mJobWork);
            return v0;
        }

    }

    // === Inner / Anonymous Class: JobIntentService$JobWorkEnqueuer ===
    // Source file: SourceFile
    final class JobIntentService$JobWorkEnqueuer extends com.onesignal.JobIntentService$WorkEnqueuer {
        private final android.app.job.JobInfo mJobInfo;
        private final android.app.job.JobScheduler mJobScheduler;

        JobIntentService$JobWorkEnqueuer(android.content.Context p0, android.content.ComponentName p1, int p2) {
            super(p1);
            this.ensureJobId(p2);
            JobInfo$Builder p1 = new JobInfo$Builder(p2, this.mComponentName);
            JobInfo$Builder p1 = p1.setOverrideDeadline(0, v1);
            JobInfo p1 = p1.build();
            this.mJobInfo = p1;
            Context p0 = p0.getApplicationContext();
            Object p0 = p0.getSystemService("jobscheduler");
            this.mJobScheduler = ((JobScheduler) p0);
        }

        void enqueueWork(android.content.Intent p0) {
            JobWorkItem p0 = d.a(p0);
            c.a(this.mJobScheduler, this.mJobInfo, p0);
        }

    }

    // === Inner / Anonymous Class: JobIntentService$WorkEnqueuer ===
    // Source file: SourceFile
    abstract class JobIntentService$WorkEnqueuer {
        final android.content.ComponentName mComponentName;
        boolean mHasJobId;
        int mJobId;

        JobIntentService$WorkEnqueuer(android.content.ComponentName p0) {
            super();
            this.mComponentName = p0;
        }

        abstract void enqueueWork(android.content.Intent p0);

        void ensureJobId(int p0) {
            if (this.mHasJobId == 0) {
                this.mHasJobId = 1;
                this.mJobId = p0;
            } else {
                if (this.mJobId == p0) {
                    return;
                }
                StringBuilder v1 = new StringBuilder();
                v1.append("Given job ID ");
                v1.append(p0);
                v1.append(" is different than previous ");
                v1.append(this.mJobId);
                String p0 = v1.toString();
                IllegalArgumentException v0 = new IllegalArgumentException(p0);
                throw v0;
            }
        }

        public void serviceProcessingFinished() {
            return;
        }

        public void serviceProcessingStarted() {
            return;
        }

        public void serviceStartReceived() {
            return;
        }

    }
}
