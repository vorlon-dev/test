package androidx.core.app;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import java.util.ArrayList;
import java.util.HashMap;
import p000.C0522cg;
import p000.i12;
import p000.j12;
import p000.k12;
import p000.l12;
import p000.m12;
import p000.o12;
import p000.p12;
import p000.q12;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class JobIntentService extends Service {
    static final boolean DEBUG = false;
    static final String TAG = "JobIntentService";
    final ArrayList<l12> mCompatQueue;
    q12 mCompatWorkEnqueuer;
    i12 mCurProcessor;
    j12 mJobImpl;
    static final Object sLock = new Object();
    static final HashMap<ComponentName, q12> sClassWorkEnqueuer = new HashMap<>();
    boolean mInterruptIfStopped = false;
    boolean mStopped = false;
    boolean mDestroyed = false;

    public JobIntentService() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.mCompatQueue = null;
        } else {
            this.mCompatQueue = new ArrayList<>();
        }
    }

    public static void enqueueWork(Context context, ComponentName componentName, int i, Intent intent) {
        if (intent == null) {
            C0522cg.m1952l("work must not be null");
            return;
        }
        synchronized (sLock) {
            q12 workEnqueuer = getWorkEnqueuer(context, componentName, true, i);
            workEnqueuer.m9025b(i);
            workEnqueuer.mo6648a(intent);
        }
    }

    public static q12 getWorkEnqueuer(Context context, ComponentName componentName, boolean z, int i) {
        q12 k12Var;
        HashMap<ComponentName, q12> map = sClassWorkEnqueuer;
        q12 q12Var = map.get(componentName);
        if (q12Var != null) {
            return q12Var;
        }
        if (Build.VERSION.SDK_INT < 26) {
            k12Var = new k12(context, componentName);
        } else {
            if (!z) {
                C0522cg.m1952l("Can't be here without a job id");
                return null;
            }
            k12Var = new p12(context, componentName, i);
        }
        map.put(componentName, k12Var);
        return k12Var;
    }

    public m12 dequeueWork() {
        j12 j12Var = this.mJobImpl;
        if (j12Var != null) {
            return ((o12) j12Var).m7941b();
        }
        synchronized (this.mCompatQueue) {
            try {
                if (this.mCompatQueue.size() <= 0) {
                    return null;
                }
                return this.mCompatQueue.remove(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean doStopCurrentWork() {
        i12 i12Var = this.mCurProcessor;
        if (i12Var != null) {
            i12Var.cancel(this.mInterruptIfStopped);
        }
        this.mStopped = true;
        return onStopCurrentWork();
    }

    public void ensureProcessorRunningLocked(boolean z) {
        if (this.mCurProcessor == null) {
            this.mCurProcessor = new i12(this);
            q12 q12Var = this.mCompatWorkEnqueuer;
            if (q12Var != null && z) {
                q12Var.mo6650d();
            }
            this.mCurProcessor.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public boolean isStopped() {
        return this.mStopped;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        j12 j12Var = this.mJobImpl;
        if (j12Var != null) {
            return ((o12) j12Var).m7940a();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.mJobImpl = new o12(this);
            this.mCompatWorkEnqueuer = null;
        } else {
            this.mJobImpl = null;
            this.mCompatWorkEnqueuer = getWorkEnqueuer(this, new ComponentName(this, getClass()), false, 0);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ArrayList<l12> arrayList = this.mCompatQueue;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.mDestroyed = true;
                this.mCompatWorkEnqueuer.mo6649c();
            }
        }
    }

    public abstract void onHandleWork(Intent intent);

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (this.mCompatQueue == null) {
            return 2;
        }
        this.mCompatWorkEnqueuer.mo6651e();
        synchronized (this.mCompatQueue) {
            ArrayList<l12> arrayList = this.mCompatQueue;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new l12(this, intent, i2));
            ensureProcessorRunningLocked(true);
        }
        return 3;
    }

    public boolean onStopCurrentWork() {
        return true;
    }

    public void processorFinished() {
        ArrayList<l12> arrayList = this.mCompatQueue;
        if (arrayList != null) {
            synchronized (arrayList) {
                try {
                    this.mCurProcessor = null;
                    ArrayList<l12> arrayList2 = this.mCompatQueue;
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        ensureProcessorRunningLocked(false);
                    } else if (!this.mDestroyed) {
                        this.mCompatWorkEnqueuer.mo6649c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void setInterruptIfStopped(boolean z) {
        this.mInterruptIfStopped = z;
    }

    public static void enqueueWork(Context context, Class<?> cls, int i, Intent intent) {
        enqueueWork(context, new ComponentName(context, cls), i, intent);
    }
}
