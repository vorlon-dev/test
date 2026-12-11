package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class yg5 extends zg5 {

    /* JADX INFO: renamed from: d */
    public final byte[] f19665d;

    /* JADX INFO: renamed from: e */
    public final int f19666e;

    /* JADX INFO: renamed from: f */
    public final int f19667f;

    public yg5(byte[] bArr, int i, int i2) {
        xg5.m11292c(i, i + i2, bArr.length);
        this.f19665d = bArr;
        this.f19666e = i;
        this.f19667f = i2;
    }

    @Override // p000.xg5
    /* JADX INFO: renamed from: a */
    public final byte mo371a(int i) {
        return this.f19665d[this.f19666e + i];
    }

    @Override // p000.xg5
    /* JADX INFO: renamed from: b */
    public final int mo372b() {
        return this.f19667f;
    }

    @Override // p000.xg5
    /* JADX INFO: renamed from: d */
    public final zg5 mo373d(int i, int i2) {
        int iM11292c = xg5.m11292c(i, i2, this.f19667f);
        if (iM11292c == 0) {
            return xg5.f18961b;
        }
        return new yg5(this.f19665d, this.f19666e + i, iM11292c);
    }

    @Override // p000.xg5
    /* JADX INFO: renamed from: f */
    public final void mo374f(int i, byte[] bArr) {
        System.arraycopy(this.f19665d, this.f19666e, bArr, 0, i);
    }

    @Override // p000.xg5
    /* JADX INFO: renamed from: g */
    public final boolean mo375g(xg5 xg5Var) {
        if (!(xg5Var instanceof ah5) && !(xg5Var instanceof yg5)) {
            return xg5Var.mo375g(this);
        }
        int iMo372b = xg5Var.mo372b();
        int i = this.f19667f;
        if (i > iMo372b) {
            throw new IllegalArgumentException("Length too large: " + i + i);
        }
        if (i > xg5Var.mo372b()) {
            C0522cg.m1952l(n32.m7628d(i, xg5Var.mo372b(), "Ran off end of other: 0, ", ", "));
            return false;
        }
        boolean z = xg5Var instanceof ah5;
        byte[] bArr = this.f19665d;
        int i2 = this.f19666e;
        if (z) {
            return xg5.m11294h(bArr, i2, 0, ((ah5) xg5Var).f325d, i);
        }
        if (!(xg5Var instanceof yg5)) {
            return xg5Var.mo373d(0, i).equals(mo373d(i2, i + i2));
        }
        yg5 yg5Var = (yg5) xg5Var;
        return xg5.m11294h(bArr, i2, yg5Var.f19666e, yg5Var.f19665d, i);
    }

    @Override // p000.xg5
    /* JADX INFO: renamed from: j */
    public final void mo376j(xj0 xj0Var) {
        xj0Var.mo3102u(this.f19665d, this.f19666e, this.f19667f);
    }

    @Override // p000.xg5
    /* JADX INFO: renamed from: k */
    public final int mo377k(int i, int i2) {
        return oh5.m8139a(i, this.f19665d, this.f19666e, i2);
    }

    @Override // p000.xg5
    /* JADX INFO: renamed from: l */
    public final bh5 mo378l() {
        return y85.m11538o(this.f19665d, this.f19666e, this.f19667f);
    }
}
