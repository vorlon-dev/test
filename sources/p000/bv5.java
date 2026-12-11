package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bv5 implements yk5 {

    /* JADX INFO: renamed from: a */
    public static final mw0 f1795a = new mw0(6);

    /* JADX INFO: renamed from: c */
    public static et5 m1661c(hp5 hp5Var) {
        bp5 bp5Var = new bp5(21);
        byte[] bArr = et5.f4581d;
        if (et5.m3450c(bp5.m1596e())) {
            return new et5(((e75) hp5Var.f6743k.f17465b).m3329b(), hp5Var.f6744l.m3329b(), bp5Var);
        }
        C0522cg.m1953m("Cipher does not implement AES GCM SIV.");
        return null;
    }
}
