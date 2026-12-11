package p000;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class u16 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final long f16673a;

    /* JADX INFO: renamed from: b */
    public final long f16674b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ se3 f16675c;

    public u16(se3 se3Var, long j, long j2) {
        Objects.requireNonNull(se3Var);
        this.f16675c = se3Var;
        this.f16673a = j;
        this.f16674b = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        au5 au5Var = ((gu5) ((f26) this.f16675c.f15405c).f19021a).f6171v;
        gu5.m4323m(au5Var);
        au5Var.m1249X(new k35(this, 8));
    }
}
