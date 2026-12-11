package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class lw3 {

    /* JADX INFO: renamed from: b */
    public static final po5 f10230b;

    /* JADX INFO: renamed from: c */
    public static final po5 f10231c;

    /* JADX INFO: renamed from: d */
    public static final po5 f10232d;

    /* JADX INFO: renamed from: e */
    public static final po5 f10233e;

    /* JADX INFO: renamed from: a */
    public static final int f10229a = nz1.m7894J(100, 12, "kotlinx.coroutines.semaphore.maxSpinCycles");

    /* JADX INFO: renamed from: f */
    public static final int f10234f = nz1.m7894J(16, 12, "kotlinx.coroutines.semaphore.segmentSize");

    static {
        int i = 5;
        f10230b = new po5("PERMIT", i);
        f10231c = new po5("TAKEN", i);
        f10232d = new po5("BROKEN", i);
        f10233e = new po5("CANCELLED", i);
    }
}
