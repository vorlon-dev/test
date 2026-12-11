package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mn3 {

    /* JADX INFO: renamed from: a */
    public final gc2 f10709a;

    /* JADX INFO: renamed from: b */
    public final boolean f10710b;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ mn3(gc2 gc2Var, boolean z, int i, si0 si0Var) {
        gc2Var = (i & 1) != 0 ? null : gc2Var;
        this(gc2Var, (i & 2) != 0 ? (gc2Var == null || gc2Var == gc2.NONE) ? false : true : z);
    }

    public mn3(gc2 gc2Var, boolean z) {
        this.f10709a = gc2Var;
        this.f10710b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public mn3() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }
}
