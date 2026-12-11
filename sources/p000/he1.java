package p000;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseIntArray;
import androidx.media3.common.C0104C;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class he1 implements Handler.Callback {

    /* JADX INFO: renamed from: E */
    public static final Status f6550E = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);

    /* JADX INFO: renamed from: F */
    public static final Status f6551F = new Status(4, "The user must be signed in to make this API call.", null, null);

    /* JADX INFO: renamed from: G */
    public static final Object f6552G = new Object();

    /* JADX INFO: renamed from: H */
    public static he1 f6553H;

    /* JADX INFO: renamed from: A */
    public final C1567ie f6554A;

    /* JADX INFO: renamed from: B */
    public final C1567ie f6555B;

    /* JADX INFO: renamed from: C */
    public final pm2 f6556C;

    /* JADX INFO: renamed from: D */
    public volatile boolean f6557D;

    /* JADX INFO: renamed from: a */
    public long f6558a;

    /* JADX INFO: renamed from: b */
    public boolean f6559b;

    /* JADX INFO: renamed from: c */
    public tc4 f6560c;

    /* JADX INFO: renamed from: d */
    public by0 f6561d;

    /* JADX INFO: renamed from: e */
    public final Context f6562e;

    /* JADX INFO: renamed from: f */
    public final ce1 f6563f;

    /* JADX INFO: renamed from: v */
    public final bm0 f6564v;

    /* JADX INFO: renamed from: w */
    public final AtomicInteger f6565w;

    /* JADX INFO: renamed from: x */
    public final AtomicInteger f6566x;

    /* JADX INFO: renamed from: y */
    public final ConcurrentHashMap f6567y;

    /* JADX INFO: renamed from: z */
    public r25 f6568z;

    public he1(Context context, Looper looper) {
        ce1 ce1Var = ce1.f2196e;
        this.f6558a = 10000L;
        this.f6559b = false;
        this.f6565w = new AtomicInteger(1);
        this.f6566x = new AtomicInteger(0);
        this.f6567y = new ConcurrentHashMap(5, 0.75f, 1);
        this.f6568z = null;
        this.f6554A = new C1567ie(0);
        this.f6555B = new C1567ie(0);
        this.f6557D = true;
        this.f6562e = context;
        pm2 pm2Var = new pm2(looper, this);
        this.f6556C = pm2Var;
        this.f6563f = ce1Var;
        this.f6564v = new bm0(ce1Var);
        PackageManager packageManager = context.getPackageManager();
        if (yk3.f19820n == null) {
            yk3.f19820n = Boolean.valueOf(pd6.m8834A() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (yk3.f19820n.booleanValue()) {
            this.f6557D = false;
        }
        pm2Var.sendMessage(pm2Var.obtainMessage(6));
    }

    /* JADX INFO: renamed from: c */
    public static Status m4498c(C2910v9 c2910v9, n60 n60Var) {
        String str = c2910v9.f17537b.f15954c;
        String strValueOf = String.valueOf(n60Var);
        return new Status(17, ba0.m1380s(new StringBuilder(String.valueOf(str).length() + 63 + strValueOf.length()), "API: ", str, " is not available on this device. Connection failed with: ", strValueOf), n60Var.f10989c, n60Var);
    }

    /* JADX INFO: renamed from: d */
    public static he1 m4499d(Context context) {
        he1 he1Var;
        HandlerThread handlerThread;
        synchronized (f6552G) {
            if (f6553H == null) {
                synchronized (q46.f13842g) {
                    try {
                        handlerThread = q46.f13844i;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            q46.f13844i = handlerThread2;
                            handlerThread2.start();
                            handlerThread = q46.f13844i;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = ce1.f2195d;
                f6553H = new he1(applicationContext, looper);
            }
            he1Var = f6553H;
        }
        return he1Var;
    }

    /* JADX INFO: renamed from: a */
    public final l35 m4500a(be1 be1Var) {
        C2910v9 c2910v9 = be1Var.f1478f;
        ConcurrentHashMap concurrentHashMap = this.f6567y;
        l35 l35Var = (l35) concurrentHashMap.get(c2910v9);
        if (l35Var == null) {
            l35Var = new l35(this, be1Var);
            concurrentHashMap.put(c2910v9, l35Var);
        }
        if (l35Var.f9651b.mo9928t()) {
            this.f6555B.add(c2910v9);
        }
        l35Var.m7088q();
        return l35Var;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    /* JADX INFO: renamed from: b */
    public final void m4501b(TaskCompletionSource taskCompletionSource, int i, be1 be1Var) {
        s35 s35Var;
        he1 he1Var;
        if (i != 0) {
            C2910v9 c2910v9 = be1Var.f1478f;
            if (m4503f()) {
                hr3 hr3Var = (hr3) gr3.m4280u().f6099b;
                boolean z = true;
                if (hr3Var != null) {
                    if (hr3Var.f6760b) {
                        boolean z2 = hr3Var.f6761c;
                        l35 l35Var = (l35) this.f6567y.get(c2910v9);
                        if (l35Var != null) {
                            od1 od1Var = l35Var.f9651b;
                            if (od1Var instanceof AbstractC3053yn) {
                                od1 od1Var2 = od1Var;
                                if (od1Var2.f19851B == null || od1Var2.m11719s()) {
                                    z = z2;
                                } else {
                                    q60 q60VarM9733a = s35.m9733a(l35Var, od1Var2, i);
                                    if (q60VarM9733a != null) {
                                        l35Var.f9661w++;
                                        z = q60VarM9733a.f13874c;
                                    }
                                }
                            }
                        } else {
                            z = z2;
                        }
                    }
                    s35Var = null;
                    he1Var = this;
                }
                he1Var = this;
                s35Var = new s35(he1Var, i, c2910v9, z ? System.currentTimeMillis() : 0L, z ? SystemClock.elapsedRealtime() : 0L);
            } else {
                s35Var = null;
                he1Var = this;
            }
            if (s35Var != null) {
                Task task = taskCompletionSource.getTask();
                pm2 pm2Var = he1Var.f6556C;
                Objects.requireNonNull(pm2Var);
                task.addOnCompleteListener(new au0(pm2Var, 2), s35Var);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m4502e(r25 r25Var) {
        synchronized (f6552G) {
            try {
                if (this.f6568z != r25Var) {
                    this.f6568z = r25Var;
                    this.f6554A.clear();
                }
                this.f6554A.addAll(r25Var.f14539e);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m4503f() {
        int i;
        if (this.f6559b) {
            return false;
        }
        hr3 hr3Var = (hr3) gr3.m4280u().f6099b;
        if (hr3Var != null && !hr3Var.f6760b) {
            return false;
        }
        SparseIntArray sparseIntArray = (SparseIntArray) this.f6564v.f1636b;
        synchronized (sparseIntArray) {
            i = sparseIntArray.get(203400000, -1);
        }
        return i == -1 || i == 0;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m4504g(n60 n60Var, int i) {
        PendingIntent activity;
        ce1 ce1Var = this.f6563f;
        ce1Var.getClass();
        Context context = this.f6562e;
        if (!rx1.m9693f(context)) {
            boolean zM7671i = n60Var.m7671i();
            int i2 = n60Var.f10988b;
            if (zM7671i) {
                activity = n60Var.f10989c;
            } else {
                activity = null;
                Intent intentM3057a = ce1Var.m3057a(i2, context, null);
                if (intentM3057a != null) {
                    activity = PendingIntent.getActivity(context, 0, intentM3057a, 201326592);
                }
            }
            if (activity != null) {
                int i3 = GoogleApiActivity.f2414b;
                Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", activity);
                intent.putExtra("failing_client_id", i);
                intent.putExtra("notify_manager", true);
                ce1Var.m1929g(context, i2, PendingIntent.getActivity(context, 0, intent, o45.f11596a | C0104C.BUFFER_FLAG_FIRST_SAMPLE));
                ce1Var.m1930h(context, n60Var, false);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final void m4505h(n60 n60Var, int i) {
        if (m4504g(n60Var, i)) {
            return;
        }
        pm2 pm2Var = this.f6556C;
        pm2Var.sendMessage(pm2Var.obtainMessage(5, i, 0, n60Var));
    }

    /* JADX WARN: Code duplicated, block: B:157:0x032e  */
    /* JADX WARN: Code duplicated, block: B:159:0x0334  */
    /* JADX WARN: Code duplicated, block: B:161:0x0366  */
    /* JADX WARN: Code duplicated, block: B:163:0x0370  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v10 l35, still in use, count: 2, list:
          (r2v10 l35) from 0x0326: IGET (r2v10 l35) A[WRAPPED] (LINE:807) l35.r int
          (r2v10 l35) from 0x032c: PHI (r2 I:??) = (r2v7 l35), (r2v10 l35) binds: [B:155:0x032b, B:209:0x032c] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r15) {
        /*
            Method dump skipped, instruction units count: 1110
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.he1.handleMessage(android.os.Message):boolean");
    }
}
