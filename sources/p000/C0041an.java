package p000;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import com.onesignal.core.services.SyncJobService;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: renamed from: an */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0041an implements bk1, fk1, fp1 {
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a */
    public final ck1 f431a;

    /* JADX INFO: renamed from: b */
    public final List f432b;

    /* JADX INFO: renamed from: c */
    public boolean f433c;

    /* JADX INFO: renamed from: d */
    public final Object f434d;

    /* JADX INFO: renamed from: e */
    public long f435e;

    /* JADX INFO: renamed from: f */
    public n54 f436f;

    public C0041an(ck1 ck1Var, mp1 mp1Var, List<? extends gk1> list) {
        ck1Var.getClass();
        mp1Var.getClass();
        list.getClass();
        this.f431a = ck1Var;
        this.f432b = list;
        this.f434d = new Object();
    }

    /* JADX INFO: renamed from: a */
    public static final void m415a(C0041an c0041an) {
        Iterator it = c0041an.f432b.iterator();
        Long l = null;
        while (it.hasNext()) {
            Long lMo4084a = ((gk1) it.next()).mo4084a();
            if (lMo4084a != null && (l == null || lMo4084a.longValue() < l.longValue())) {
                l = lMo4084a;
            }
        }
        if (l != null) {
            long jLongValue = l.longValue();
            synchronized (c0041an.f434d) {
                if (c0041an.f435e != 0 && System.currentTimeMillis() + jLongValue > c0041an.f435e) {
                    String str = "OSSyncService scheduleSyncTask already update scheduled nextScheduledSyncTimeMs: " + c0041an.f435e;
                    qd2 qd2Var = qd2.f14085a;
                    qd2.m9188c(gc2.DEBUG, str, null);
                    return;
                }
                if (jLongValue < 5000) {
                    jLongValue = 5000;
                }
                synchronized (c0041an.f434d) {
                    c0041an.m418d(jLongValue);
                    Unit unit = Unit.INSTANCE;
                }
                c0041an.f435e = System.currentTimeMillis() + jLongValue;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m416b() {
        String strConcat = C0041an.class.getSimpleName().concat(" cancel background sync");
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, strConcat, null);
        synchronized (this.f434d) {
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f431a).f3046e;
            context.getClass();
            Object systemService = context.getSystemService("jobscheduler");
            systemService.getClass();
            ((JobScheduler) systemService).cancel(2071862118);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: c */
    public final Object m417c(SyncJobService.C1096c c1096c) throws Throwable {
        Object objM10298q = u30.m10298q(new C1394en(this, null), c1096c);
        return objM10298q == vz1.getCOROUTINE_SUSPENDED() ? objM10298q : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: d */
    public final void m418d(long j) {
        n54 n54Var;
        String strM1372k = ba0.m1372k(j, "OSBackgroundSync scheduleSyncServiceAsJob:atTime: ");
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, strM1372k, null);
        ViewTreeObserverOnGlobalLayoutListenerC1093a viewTreeObserverOnGlobalLayoutListenerC1093a = (ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f431a;
        Context context = viewTreeObserverOnGlobalLayoutListenerC1093a.f3046e;
        context.getClass();
        Object systemService = context.getSystemService("jobscheduler");
        systemService.getClass();
        Iterator<JobInfo> it = ((JobScheduler) systemService).getAllPendingJobs().iterator();
        while (it.hasNext()) {
            if (it.next().getId() == 2071862118 && (n54Var = this.f436f) != null && n54Var.isActive()) {
                qd2.m9188c(gc2.VERBOSE, "OSBackgroundSync scheduleSyncServiceAsJob Scheduler already running!", null);
                this.f433c = true;
                return;
            }
        }
        Context context2 = viewTreeObserverOnGlobalLayoutListenerC1093a.f3046e;
        context2.getClass();
        JobInfo.Builder builder = new JobInfo.Builder(2071862118, new ComponentName(context2, (Class<?>) SyncJobService.class));
        builder.setMinimumLatency(j).setRequiredNetworkType(1);
        Context context3 = viewTreeObserverOnGlobalLayoutListenerC1093a.f3046e;
        context3.getClass();
        if (ym4.m11690e(context3, "android.permission.RECEIVE_BOOT_COMPLETED") == 0) {
            builder.setPersisted(true);
        }
        Context context4 = viewTreeObserverOnGlobalLayoutListenerC1093a.f3046e;
        context4.getClass();
        Object systemService2 = context4.getSystemService("jobscheduler");
        systemService2.getClass();
        try {
            qd2.m9188c(gc2.INFO, "OSBackgroundSync scheduleSyncServiceAsJob:result: " + ((JobScheduler) systemService2).schedule(builder.build()), null);
        } catch (NullPointerException e) {
            qd2.m9188c(gc2.INFO, "scheduleSyncServiceAsJob called JobScheduler.jobScheduler which triggered an internal null Android error. Skipping job.", e);
        }
    }

    @Override // p000.bk1
    /* JADX INFO: renamed from: o */
    public final void mo324o() {
        xd4.m11263e(new C0530cn(this));
    }

    @Override // p000.fp1
    public final void start() {
        ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f431a).m2605b(this);
    }

    @Override // p000.bk1
    /* JADX INFO: renamed from: z */
    public final void mo325z(boolean z) {
        xd4.m11263e(new C0486bn(this));
    }

    /* JADX INFO: renamed from: an$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class a {
        public /* synthetic */ a(si0 si0Var) {
            this();
        }

        private a() {
        }
    }
}
