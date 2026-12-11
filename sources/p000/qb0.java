package p000;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qb0 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ tb0 f14032a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f14033b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f14034c;

    public /* synthetic */ qb0(tb0 tb0Var, long j, String str) {
        this.f14032a = tb0Var;
        this.f14033b = j;
        this.f14034c = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        tb0 tb0Var = this.f14032a;
        return tb0Var.f16015p.f5783b.m3047d(new rb0(tb0Var, this.f14033b, this.f14034c, 0));
    }
}
