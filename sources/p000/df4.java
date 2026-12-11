package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class df4 {
    /* JADX INFO: renamed from: a */
    public static final void m3075a(df4 df4Var, long j, int i) {
        df4Var.getClass();
        if (i < 0 || i >= 1000000000) {
            C0522cg.m1951k(n32.m7629e(i, "Timestamp nanoseconds out of range: "));
        } else if (-62135596800L > j || j >= 253402300800L) {
            C0522cg.m1951k(ba0.m1372k(j, "Timestamp seconds out of range: "));
        }
    }
}
