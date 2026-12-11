package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ut5 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    public final String f17203a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ au5 f17204b;

    public ut5(au5 au5Var, String str) {
        this.f17204b = au5Var;
        this.f17203a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        cs5 cs5Var = ((gu5) this.f17204b.f19021a).f6170f;
        gu5.m4323m(cs5Var);
        cs5Var.f3248f.m12036b(th, this.f17203a);
    }
}
