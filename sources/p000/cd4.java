package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class cd4 {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal f2185a = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    public static ht0 m1922a() {
        ThreadLocal threadLocal = f2185a;
        ht0 ht0Var = (ht0) threadLocal.get();
        if (ht0Var != null) {
            return ht0Var;
        }
        C2969wp c2969wp = new C2969wp(Thread.currentThread());
        threadLocal.set(c2969wp);
        return c2969wp;
    }
}
