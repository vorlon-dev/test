package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ht0 extends ha0 {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f6780e = 0;

    /* JADX INFO: renamed from: b */
    public long f6781b;

    /* JADX INFO: renamed from: c */
    public boolean f6782c;

    /* JADX INFO: renamed from: d */
    public C2869ud f6783d;

    /* JADX INFO: renamed from: Q */
    public final void m4554Q(boolean z) {
        long j = this.f6781b - (z ? 4294967296L : 1L);
        this.f6781b = j;
        if (j <= 0 && this.f6782c) {
            shutdown();
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m4555S(cn0 cn0Var) {
        C2869ud c2869ud = this.f6783d;
        if (c2869ud == null) {
            c2869ud = new C2869ud();
            this.f6783d = c2869ud;
        }
        c2869ud.addLast(cn0Var);
    }

    /* JADX INFO: renamed from: T */
    public final void m4556T(boolean z) {
        this.f6781b = (z ? 4294967296L : 1L) + this.f6781b;
        if (z) {
            return;
        }
        this.f6782c = true;
    }

    /* JADX INFO: renamed from: U */
    public abstract long mo4557U();

    /* JADX INFO: renamed from: V */
    public final boolean m4558V() {
        C2869ud c2869ud = this.f6783d;
        if (c2869ud == null) {
            return false;
        }
        cn0 cn0Var = (cn0) (c2869ud.isEmpty() ? null : c2869ud.removeFirst());
        if (cn0Var == null) {
            return false;
        }
        cn0Var.run();
        return true;
    }

    public abstract void shutdown();
}
