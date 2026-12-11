package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yv3 {
    public static final vv3 Companion = new vv3();

    /* JADX INFO: renamed from: a */
    public final byte[] f20041a;

    /* JADX INFO: renamed from: b */
    public int f20042b;

    /* JADX INFO: renamed from: c */
    public int f20043c;

    /* JADX INFO: renamed from: d */
    public boolean f20044d;

    /* JADX INFO: renamed from: e */
    public final boolean f20045e;

    /* JADX INFO: renamed from: f */
    public yv3 f20046f;

    /* JADX INFO: renamed from: g */
    public yv3 f20047g;

    public yv3(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        bArr.getClass();
        this.f20041a = bArr;
        this.f20042b = i;
        this.f20043c = i2;
        this.f20044d = z;
        this.f20045e = z2;
    }

    /* JADX INFO: renamed from: a */
    public final yv3 m11762a() {
        yv3 yv3Var = this.f20046f;
        if (yv3Var == this) {
            yv3Var = null;
        }
        yv3 yv3Var2 = this.f20047g;
        yv3Var2.getClass();
        yv3Var2.f20046f = this.f20046f;
        yv3 yv3Var3 = this.f20046f;
        yv3Var3.getClass();
        yv3Var3.f20047g = this.f20047g;
        this.f20046f = null;
        this.f20047g = null;
        return yv3Var;
    }

    /* JADX INFO: renamed from: b */
    public final void m11763b(yv3 yv3Var) {
        yv3Var.getClass();
        yv3Var.f20047g = this;
        yv3Var.f20046f = this.f20046f;
        yv3 yv3Var2 = this.f20046f;
        yv3Var2.getClass();
        yv3Var2.f20047g = yv3Var;
        this.f20046f = yv3Var;
    }

    /* JADX INFO: renamed from: c */
    public final yv3 m11764c() {
        this.f20044d = true;
        return new yv3(this.f20041a, this.f20042b, this.f20043c, true, false);
    }

    /* JADX INFO: renamed from: d */
    public final void m11765d(yv3 yv3Var, int i) {
        yv3Var.getClass();
        if (!yv3Var.f20045e) {
            C0522cg.m1953m("only owner can write");
            return;
        }
        int i2 = yv3Var.f20043c;
        int i3 = i2 + i;
        if (i3 > 8192) {
            if (yv3Var.f20044d) {
                a73.m203n();
                return;
            }
            int i4 = yv3Var.f20042b;
            if (i3 - i4 > 8192) {
                a73.m203n();
                return;
            }
            byte[] bArr = yv3Var.f20041a;
            AbstractC2606oe.m8096m(bArr, bArr, 0, i4, i2, 2);
            yv3Var.f20043c -= yv3Var.f20042b;
            yv3Var.f20042b = 0;
        }
        byte[] bArr2 = yv3Var.f20041a;
        int i5 = yv3Var.f20043c;
        int i6 = this.f20042b;
        AbstractC2606oe.m8090j(this.f20041a, i5, i6, bArr2, i6 + i);
        yv3Var.f20043c += i;
        this.f20042b += i;
    }

    public yv3() {
        this.f20041a = new byte[8192];
        this.f20045e = true;
        this.f20044d = false;
    }
}
