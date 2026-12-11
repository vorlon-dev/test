package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class iq0 {
    private static final hq0 Companion = new hq0();

    /* JADX INFO: renamed from: e */
    public static final long[] f7466e = new long[0];

    /* JADX INFO: renamed from: a */
    public final ww3 f7467a;

    /* JADX INFO: renamed from: b */
    public final t22 f7468b;

    /* JADX INFO: renamed from: c */
    public long f7469c;

    /* JADX INFO: renamed from: d */
    public final long[] f7470d;

    public iq0(ww3 ww3Var, t22 t22Var) {
        ww3Var.getClass();
        this.f7467a = ww3Var;
        this.f7468b = t22Var;
        int iMo352d = ww3Var.mo352d();
        if (iMo352d <= 64) {
            this.f7469c = iMo352d != 64 ? (-1) << iMo352d : 0L;
            this.f7470d = f7466e;
            return;
        }
        this.f7469c = 0L;
        int i = (iMo352d - 1) >>> 6;
        long[] jArr = new long[i];
        if ((iMo352d & 63) != 0) {
            jArr[i - 1] = (-1) << iMo352d;
        }
        this.f7470d = jArr;
    }
}
