package p000;

import java.util.IdentityHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class r14 {

    /* JADX INFO: renamed from: d */
    public static final r14 f14518d = new r14(new xp0(28));

    /* JADX INFO: renamed from: a */
    public final IdentityHashMap f14519a = new IdentityHashMap();

    /* JADX INFO: renamed from: b */
    public final xp0 f14520b;

    /* JADX INFO: renamed from: c */
    public ScheduledExecutorService f14521c;

    public r14(xp0 xp0Var) {
        this.f14520b = xp0Var;
    }

    /* JADX INFO: renamed from: a */
    public static Object m9439a(q14 q14Var) {
        Object obj;
        r14 r14Var = f14518d;
        synchronized (r14Var) {
            try {
                p14 p14Var = (p14) r14Var.f14519a.get(q14Var);
                if (p14Var == null) {
                    p14Var = new p14(q14Var.create());
                    r14Var.f14519a.put(q14Var, p14Var);
                }
                ScheduledFuture scheduledFuture = p14Var.f13069c;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                    p14Var.f13069c = null;
                }
                p14Var.f13068b++;
                obj = p14Var.f13067a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: b */
    public static void m9440b(q14 q14Var, Object obj) {
        r14 r14Var = f14518d;
        synchronized (r14Var) {
            try {
                p14 p14Var = (p14) r14Var.f14519a.get(q14Var);
                if (p14Var == null) {
                    throw new IllegalArgumentException("No cached instance found for " + q14Var);
                }
                jd1.m6443o(obj == p14Var.f13067a, "Releasing the wrong instance");
                jd1.m6401A(p14Var.f13068b > 0, "Refcount has already reached zero");
                int i = p14Var.f13068b - 1;
                p14Var.f13068b = i;
                if (i == 0) {
                    jd1.m6401A(p14Var.f13069c == null, "Destroy task already scheduled");
                    if (r14Var.f14521c == null) {
                        r14Var.f14520b.getClass();
                        r14Var.f14521c = Executors.newSingleThreadScheduledExecutor(kf1.m6757e("grpc-shared-destroyer-%d"));
                    }
                    p14Var.f13069c = r14Var.f14521c.schedule(new yb2(new RunnableC2679q(r14Var, p14Var, q14Var, obj, 4)), 1L, TimeUnit.SECONDS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
