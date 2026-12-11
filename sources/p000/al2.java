package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class al2 extends cl2 {

    /* JADX INFO: renamed from: e */
    public final bl2 f419e;

    public al2(String str, bl2 bl2Var) {
        super(bl2Var, str, false);
        jd1.m6445q(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
        jd1.m6448t(bl2Var, "marshaller");
        this.f419e = bl2Var;
    }

    @Override // p000.cl2
    /* JADX INFO: renamed from: a */
    public final Object mo398a(byte[] bArr) {
        return this.f419e.mo1520f(new String(bArr, AbstractC2582ny.f11451a));
    }

    @Override // p000.cl2
    /* JADX INFO: renamed from: b */
    public final byte[] mo399b(Object obj) {
        String strMo1519a = this.f419e.mo1519a(obj);
        jd1.m6448t(strMo1519a, "null marshaller.toAsciiString()");
        return strMo1519a.getBytes(AbstractC2582ny.f11451a);
    }
}
