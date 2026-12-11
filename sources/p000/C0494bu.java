package p000;

/* JADX INFO: renamed from: bu */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0494bu extends C1454fu {

    /* JADX INFO: renamed from: e */
    public final int f1753e;

    /* JADX INFO: renamed from: f */
    public final int f1754f;

    public C0494bu(byte[] bArr, int i, int i2) {
        super(bArr);
        C1454fu.m3893b(i, i + i2, bArr.length);
        this.f1753e = i;
        this.f1754f = i2;
    }

    @Override // p000.C1454fu
    /* JADX INFO: renamed from: a */
    public final byte mo1646a(int i) {
        int i2 = this.f1754f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.f5404b[this.f1753e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(n32.m7629e(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(n32.m7628d(i, i2, "Index > length: ", ", "));
    }

    @Override // p000.C1454fu
    /* JADX INFO: renamed from: d */
    public final void mo1647d(int i, byte[] bArr) {
        System.arraycopy(this.f5404b, this.f1753e, bArr, 0, i);
    }

    @Override // p000.C1454fu
    /* JADX INFO: renamed from: e */
    public final int mo1648e() {
        return this.f1753e;
    }

    @Override // p000.C1454fu
    /* JADX INFO: renamed from: f */
    public final byte mo1649f(int i) {
        return this.f5404b[this.f1753e + i];
    }

    @Override // p000.C1454fu
    public final int size() {
        return this.f1754f;
    }
}
