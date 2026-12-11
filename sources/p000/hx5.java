package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class hx5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6852a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ vv5 f6853b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f6854c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f6855d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ zx5 f6856e;

    public /* synthetic */ hx5(zx5 zx5Var, vv5 vv5Var, long j, boolean z, int i) {
        this.f6852a = i;
        this.f6853b = vv5Var;
        this.f6854c = j;
        this.f6855d = z;
        this.f6856e = zx5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f6852a;
        long j = this.f6854c;
        boolean z = this.f6855d;
        vv5 vv5Var = this.f6853b;
        zx5 zx5Var = this.f6856e;
        switch (i) {
            case 0:
                zx5Var.m12117o0(vv5Var);
                zx5Var.m12107e0(vv5Var, j, z);
                break;
            default:
                zx5Var.m12117o0(vv5Var);
                zx5Var.m12107e0(vv5Var, j, z);
                break;
        }
    }
}
