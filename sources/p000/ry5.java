package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ry5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ oy5 f15083a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ oy5 f15084b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f15085c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f15086d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ zy5 f15087e;

    public ry5(zy5 zy5Var, oy5 oy5Var, oy5 oy5Var2, long j, boolean z) {
        this.f15083a = oy5Var;
        this.f15084b = oy5Var2;
        this.f15085c = j;
        this.f15086d = z;
        this.f15087e = zy5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f15087e.m12124U(this.f15083a, this.f15084b, this.f15085c, this.f15086d, null);
    }
}
