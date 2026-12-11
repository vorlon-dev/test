package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ah5 extends zg5 {

    /* JADX INFO: renamed from: d */
    public final byte[] f325d;

    public ah5(byte[] bArr) {
        bArr.getClass();
        this.f325d = bArr;
    }

    @Override // p000.xg5
    /* JADX INFO: renamed from: a */
    public final byte mo371a(int i) {
        return this.f325d[i];
    }

    @Override // p000.xg5
    /* JADX INFO: renamed from: b */
    public final int mo372b() {
        return this.f325d.length;
    }

    @Override // p000.xg5
    /* JADX INFO: renamed from: d */
    public final zg5 mo373d(int i, int i2) {
        byte[] bArr = this.f325d;
        int iM11292c = xg5.m11292c(0, i2, bArr.length);
        return iM11292c == 0 ? xg5.f18961b : new yg5(bArr, 0, iM11292c);
    }

    @Override // p000.xg5
    /* JADX INFO: renamed from: f */
    public final void mo374f(int i, byte[] bArr) {
        System.arraycopy(this.f325d, 0, bArr, 0, i);
    }

    @Override // p000.xg5
    /* JADX INFO: renamed from: g */
    public final boolean mo375g(xg5 xg5Var) {
        boolean z = xg5Var instanceof ah5;
        byte[] bArr = this.f325d;
        if (z) {
            return Arrays.equals(bArr, ((ah5) xg5Var).f325d);
        }
        if (!(xg5Var instanceof yg5)) {
            return xg5Var.mo375g(this);
        }
        int length = bArr.length;
        if (length > xg5Var.mo372b()) {
            nl5.m7794b(length, bArr.length);
            return false;
        }
        if (length > xg5Var.mo372b()) {
            C0522cg.m1952l(n32.m7628d(length, xg5Var.mo372b(), "Ran off end of other: 0, ", ", "));
            return false;
        }
        if (xg5Var instanceof ah5) {
            return xg5.m11294h(bArr, 0, 0, ((ah5) xg5Var).f325d, length);
        }
        yg5 yg5Var = (yg5) xg5Var;
        return xg5.m11294h(bArr, 0, yg5Var.f19666e, yg5Var.f19665d, length);
    }

    @Override // p000.xg5
    /* JADX INFO: renamed from: j */
    public final void mo376j(xj0 xj0Var) {
        byte[] bArr = this.f325d;
        xj0Var.mo3102u(bArr, 0, bArr.length);
    }

    @Override // p000.xg5
    /* JADX INFO: renamed from: k */
    public final int mo377k(int i, int i2) {
        return oh5.m8139a(i, this.f325d, 0, i2);
    }

    @Override // p000.xg5
    /* JADX INFO: renamed from: l */
    public final bh5 mo378l() {
        byte[] bArr = this.f325d;
        return y85.m11538o(bArr, 0, bArr.length);
    }
}
