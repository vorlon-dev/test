package p000;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class h64 {

    /* JADX INFO: renamed from: a */
    public final nz1[] f6392a;

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f6393b = new AtomicBoolean(false);

    static {
        new h64(new nz1[0]);
    }

    public h64(nz1[] nz1VarArr) {
        this.f6392a = nz1VarArr;
    }

    /* JADX INFO: renamed from: a */
    public final void m4433a(long j) {
        for (nz1 nz1Var : this.f6392a) {
            nz1Var.mo7427x(j);
        }
    }
}
