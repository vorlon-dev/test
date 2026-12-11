package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class si1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15473a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ a52 f15474b;

    public si1(a52 a52Var, long j) {
        this.f15474b = a52Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f15473a;
        a52 a52Var = this.f15474b;
        switch (i) {
            case 0:
                a52Var.getClass();
                break;
            default:
                ((k23) a52Var.f91a.f9110b).mo1997d(j64.f8227o.m6334h("Keepalive failed. The connection is likely gone"));
                break;
        }
    }

    public si1(a52 a52Var, Throwable th) {
        this.f15474b = a52Var;
    }
}
