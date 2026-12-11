package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class cc6 extends dc6 {

    /* JADX INFO: renamed from: e */
    public static final dc6 f2175e;

    /* JADX INFO: renamed from: f */
    public static final dc6 f2176f;

    static {
        dc6 dc6VarM3041b = new cc6(null, new w24(0)).m3041b();
        f2175e = dc6VarM3041b;
        cc6 cc6Var = new cc6(dc6VarM3041b, new w24(0));
        boolean z = !cc6Var.f3590c;
        Boolean bool = Boolean.TRUE;
        jd1.m6401A(z, "Can't mutate after handing to trace");
        jd1.m6401A(!cc6Var.m3042c(), "Key already present");
        cc6Var.f3589b.put(dc6.f3587d, bool);
        f2176f = cc6Var.m3041b();
    }
}
