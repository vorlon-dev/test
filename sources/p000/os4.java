package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public interface os4 {
    public static final ns4 Companion = ns4.f11351a;

    /* JADX INFO: renamed from: a */
    default hs4 mo7296a(Class cls, vq2 vq2Var) {
        return mo7297c(cls);
    }

    /* JADX INFO: renamed from: b */
    default hs4 mo3883b(C1337dz c1337dz, vq2 vq2Var) {
        return mo7296a(lh0.m7202A(c1337dz), vq2Var);
    }

    /* JADX INFO: renamed from: c */
    default hs4 mo7297c(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }
}
