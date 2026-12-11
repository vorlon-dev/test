package p000;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xv3 {
    public static final wv3 Companion = new wv3();

    /* JADX INFO: renamed from: a */
    public final byte[] f19216a;

    /* JADX INFO: renamed from: b */
    public int f19217b;

    /* JADX INFO: renamed from: c */
    public int f19218c;

    /* JADX INFO: renamed from: d */
    public dm3 f19219d;

    /* JADX INFO: renamed from: e */
    public boolean f19220e;

    /* JADX INFO: renamed from: f */
    public xv3 f19221f;

    /* JADX INFO: renamed from: g */
    public xv3 f19222g;

    public xv3() {
        this.f19216a = new byte[8192];
        this.f19220e = true;
        this.f19219d = null;
    }

    /* JADX INFO: renamed from: a */
    public final int m11418a() {
        return this.f19216a.length - this.f19218c;
    }

    /* JADX INFO: renamed from: b */
    public final int m11419b() {
        return this.f19218c - this.f19217b;
    }

    /* JADX INFO: renamed from: c */
    public final byte m11420c(int i) {
        return this.f19216a[this.f19217b + i];
    }

    /* JADX INFO: renamed from: d */
    public final xv3 m11421d() {
        xv3 xv3Var = this.f19221f;
        xv3 xv3Var2 = this.f19222g;
        if (xv3Var2 != null) {
            xv3Var2.getClass();
            xv3Var2.f19221f = this.f19221f;
        }
        xv3 xv3Var3 = this.f19221f;
        if (xv3Var3 != null) {
            xv3Var3.getClass();
            xv3Var3.f19222g = this.f19222g;
        }
        this.f19221f = null;
        this.f19222g = null;
        return xv3Var;
    }

    /* JADX INFO: renamed from: e */
    public final void m11422e(xv3 xv3Var) {
        xv3Var.getClass();
        xv3Var.f19222g = this;
        xv3Var.f19221f = this.f19221f;
        xv3 xv3Var2 = this.f19221f;
        if (xv3Var2 != null) {
            xv3Var2.f19222g = xv3Var;
        }
        this.f19221f = xv3Var;
    }

    /* JADX INFO: renamed from: f */
    public final xv3 m11423f() {
        dm3 dm3Var = this.f19219d;
        if (dm3Var == null) {
            xv3 xv3Var = cw3.f3286a;
            dm3Var = new dm3();
            this.f19219d = dm3Var;
        }
        int i = this.f19217b;
        int i2 = this.f19218c;
        dm3.f3811b.incrementAndGet(dm3Var);
        Unit unit = Unit.INSTANCE;
        return new xv3(this.f19216a, i, i2, dm3Var);
    }

    /* JADX INFO: renamed from: g */
    public final void m11424g(xv3 xv3Var, int i) {
        xv3Var.getClass();
        if (!xv3Var.f19220e) {
            C0522cg.m1953m("only owner can write");
            return;
        }
        if (xv3Var.f19218c + i > 8192) {
            dm3 dm3Var = xv3Var.f19219d;
            if (dm3Var != null && dm3Var.f3812a > 0) {
                a73.m203n();
                return;
            }
            int i2 = xv3Var.f19218c;
            int i3 = xv3Var.f19217b;
            if ((i2 + i) - i3 > 8192) {
                a73.m203n();
                return;
            }
            byte[] bArr = xv3Var.f19216a;
            AbstractC2606oe.m8096m(bArr, bArr, 0, i3, i2, 2);
            xv3Var.f19218c -= xv3Var.f19217b;
            xv3Var.f19217b = 0;
        }
        byte[] bArr2 = this.f19216a;
        byte[] bArr3 = xv3Var.f19216a;
        int i4 = xv3Var.f19218c;
        int i5 = this.f19217b;
        AbstractC2606oe.m8090j(bArr2, i4, i5, bArr3, i5 + i);
        xv3Var.f19218c += i;
        this.f19217b += i;
    }

    public xv3(byte[] bArr, int i, int i2, dm3 dm3Var) {
        this.f19216a = bArr;
        this.f19217b = i;
        this.f19218c = i2;
        this.f19219d = dm3Var;
        this.f19220e = false;
    }
}
