package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class dl2 extends cl2 {

    /* JADX INFO: renamed from: e */
    public final el2 f3777e;

    public dl2(String str, boolean z, el2 el2Var) {
        super(el2Var, str, z);
        jd1.m6445q(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
        this.f3777e = el2Var;
    }

    @Override // p000.cl2
    /* JADX INFO: renamed from: a */
    public final Object mo398a(byte[] bArr) {
        return this.f3777e.mo3421d(bArr);
    }

    @Override // p000.cl2
    /* JADX INFO: renamed from: b */
    public final byte[] mo399b(Object obj) {
        byte[] bArrMo3420a = this.f3777e.mo3420a(obj);
        jd1.m6448t(bArrMo3420a, "null marshaller.toAsciiString()");
        return bArrMo3420a;
    }
}
