package p000;

import com.google.protobuf.GeneratedMessageLite;
import java.util.concurrent.ExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c00 {

    /* JADX INFO: renamed from: a */
    public static final Logger f1921a = Logger.getLogger(c00.class.getName());

    /* JADX INFO: renamed from: b */
    public static final boolean f1922b;

    /* JADX INFO: renamed from: c */
    public static final C3108zu f1923c;

    static {
        f1922b = !vx5.m10777r(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE")) && Boolean.parseBoolean(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE"));
        f1923c = new C3108zu("internal-stub-type");
    }

    /* JADX INFO: renamed from: a */
    public static void m1727a(AbstractC2634oz abstractC2634oz, GeneratedMessageLite generatedMessageLite, w64 w64Var) {
        jd1.m6448t(w64Var, "responseObserver");
        m1728b(abstractC2634oz, generatedMessageLite, new C3120zz(w64Var, new C2981wz(abstractC2634oz, false)));
    }

    /* JADX INFO: renamed from: b */
    public static void m1728b(AbstractC2634oz abstractC2634oz, Object obj, AbstractC3067yz abstractC3067yz) {
        abstractC2634oz.start(abstractC3067yz, new fl2());
        abstractC3067yz.mo10540a();
        try {
            abstractC2634oz.sendMessage(obj);
            abstractC2634oz.halfClose();
        } catch (Error | RuntimeException e) {
            m1731e(abstractC2634oz, e);
            throw null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static C2938vz m1729c(AbstractC2489lw abstractC2489lw, sl2 sl2Var, C0447av c0447av, GeneratedMessageLite generatedMessageLite) {
        AbstractC2634oz abstractC2634ozMo1454g = abstractC2489lw.mo1454g(sl2Var, c0447av.m1258e(f1923c, a00.f2a));
        C2938vz c2938vz = new C2938vz(abstractC2634ozMo1454g);
        m1728b(abstractC2634ozMo1454g, generatedMessageLite, c2938vz.f17992b);
        return c2938vz;
    }

    /* JADX INFO: renamed from: d */
    public static Object m1730d(AbstractC2489lw abstractC2489lw, sl2 sl2Var, C0447av c0447av, GeneratedMessageLite generatedMessageLite) throws Throwable {
        b00 b00Var = new b00();
        C2527ml c2527mlM1254b = C0447av.m1254b(c0447av.m1258e(f1923c, a00.f2a));
        c2527mlM1254b.f10674e = b00Var;
        AbstractC2634oz abstractC2634ozMo1454g = abstractC2489lw.mo1454g(sl2Var, new C0447av(c2527mlM1254b));
        boolean z = false;
        try {
            try {
                C3021xz c3021xzM1732f = m1732f(abstractC2634ozMo1454g, generatedMessageLite);
                while (!c3021xzM1732f.isDone()) {
                    try {
                        b00Var.m1303a();
                    } catch (InterruptedException e) {
                        try {
                            abstractC2634ozMo1454g.cancel("Thread interrupted", e);
                            z = true;
                        } catch (Error e2) {
                            e = e2;
                            m1731e(abstractC2634ozMo1454g, e);
                            throw null;
                        } catch (RuntimeException e3) {
                            e = e3;
                            m1731e(abstractC2634ozMo1454g, e);
                            throw null;
                        } catch (Throwable th) {
                            th = th;
                            z = true;
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                            throw th;
                        }
                    }
                }
                b00Var.shutdown();
                Object objM1733g = m1733g(c3021xzM1732f);
                if (z) {
                    Thread.currentThread().interrupt();
                }
                return objM1733g;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Error e4) {
            e = e4;
        } catch (RuntimeException e5) {
            e = e5;
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m1731e(AbstractC2634oz abstractC2634oz, Throwable th) {
        try {
            abstractC2634oz.cancel(null, th);
        } catch (Error | RuntimeException e) {
            f1921a.log(Level.SEVERE, "RuntimeException encountered while closing call", e);
        }
        if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        }
        if (!(th instanceof Error)) {
            throw new AssertionError(th);
        }
        throw ((Error) th);
    }

    /* JADX INFO: renamed from: f */
    public static C3021xz m1732f(AbstractC2634oz abstractC2634oz, Object obj) {
        C3021xz c3021xz = new C3021xz(abstractC2634oz);
        m1728b(abstractC2634oz, obj, new C3120zz(c3021xz));
        return c3021xz;
    }

    /* JADX INFO: renamed from: g */
    public static Object m1733g(C3021xz c3021xz) {
        try {
            return c3021xz.get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw j64.f8218f.m6334h("Thread interrupted").m6333g(e).m6330a();
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            jd1.m6448t(cause, "t");
            for (Throwable cause2 = cause; cause2 != null; cause2 = cause2.getCause()) {
                if (cause2 instanceof k64) {
                    throw new m64(((k64) cause2).f8974a, null);
                }
                if (cause2 instanceof m64) {
                    m64 m64Var = (m64) cause2;
                    throw new m64(m64Var.f10377a, m64Var.f10378b);
                }
            }
            throw j64.f8219g.m6334h("unexpected exception").m6333g(cause).m6330a();
        }
    }
}
