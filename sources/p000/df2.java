package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class df2 {

    /* JADX INFO: renamed from: a */
    public final kk3 f3636a;

    /* JADX INFO: renamed from: b */
    public final a10 f3637b;

    /* JADX INFO: renamed from: c */
    public final u96 f3638c;

    /* JADX INFO: renamed from: d */
    public final u96 f3639d;

    /* JADX INFO: renamed from: e */
    public cf2[] f3640e = new cf2[10];

    /* JADX INFO: renamed from: f */
    public int f3641f;

    /* JADX INFO: renamed from: g */
    public boolean f3642g;

    /* JADX INFO: renamed from: h */
    public int[] f3643h;

    /* JADX INFO: renamed from: i */
    public int f3644i;

    public df2(kk3 kk3Var) {
        a10 a10Var = kk3Var.f9309b;
        this.f3637b = a10Var;
        this.f3636a = kk3Var;
        this.f3638c = new u96(a10Var.f21b);
        this.f3639d = new u96(a10Var.f21b);
        int i = a10Var.f23d;
        this.f3643h = new int[i < 2 ? 2 : i];
    }

    /* JADX INFO: renamed from: a */
    public final cf2 m3072a(u96 u96Var, int i, int i2, int[] iArr, int i3, cf2 cf2Var) {
        cf2 cf2Var2;
        int[] iArr2;
        cf2 cf2Var3;
        if (i == 0) {
            return cf2Var;
        }
        int[] iArr3 = (int[]) u96Var.f16851e;
        cf2[] cf2VarArr = (cf2[]) u96Var.f16849c;
        int[] iArr4 = (int[]) u96Var.f16850d;
        int i4 = iArr3[i];
        int i5 = u96Var.f16848b;
        if (i4 < i5 && iArr4[i4] == i) {
            return cf2Var;
        }
        u96Var.f16848b = i5 + 1;
        iArr3[i] = i5;
        cf2VarArr[i5] = null;
        iArr4[i5] = i;
        kx1 kx1Var = ((kx1[]) this.f3637b.f24e)[i];
        switch (kx1Var.f9516a) {
            case 1:
            case 2:
                return m3072a(u96Var, kx1Var.f9518c, i2, iArr, i3, m3072a(u96Var, kx1Var.f9517b, i2, iArr, i3, cf2Var));
            case 3:
                int i6 = kx1Var.f9518c;
                if (i6 >= this.f3644i) {
                    return m3072a(u96Var, kx1Var.f9517b, i2, iArr, i3, cf2Var);
                }
                int i7 = iArr[i6];
                iArr[i6] = i2;
                m3072a(u96Var, kx1Var.f9517b, i2, iArr, i3, null);
                iArr[kx1Var.f9518c] = i7;
                return cf2Var;
            case 4:
                return (kx1Var.f9518c & (~i3)) == 0 ? m3072a(u96Var, kx1Var.f9517b, i2, iArr, i3, cf2Var) : cf2Var;
            case 5:
                return cf2Var;
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
                if (cf2Var == null) {
                    int i8 = this.f3641f;
                    if (i8 > 0) {
                        int i9 = i8 - 1;
                        this.f3641f = i9;
                        cf2Var3 = this.f3640e[i9];
                    } else {
                        int length = this.f3643h.length;
                        cf2Var3 = new cf2();
                        cf2Var3.f2224a = new int[length];
                    }
                    cf2Var2 = cf2Var3;
                    cf2Var2.f2225b = kx1Var;
                } else {
                    cf2Var.f2225b = kx1Var;
                    cf2Var2 = cf2Var;
                }
                int i10 = this.f3644i;
                if (i10 > 0 && (iArr2 = cf2Var2.f2224a) != iArr) {
                    System.arraycopy(iArr, 0, iArr2, 0, i10);
                }
                cf2VarArr[i5] = cf2Var2;
                return null;
            case 7:
                return m3072a(u96Var, kx1Var.f9517b, i2, iArr, i3, cf2Var);
            default:
                C0522cg.m1953m("unhandled");
                return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3073b(cf2 cf2Var) {
        cf2[] cf2VarArr = this.f3640e;
        if (cf2VarArr.length <= this.f3641f) {
            this.f3640e = (cf2[]) Arrays.copyOf(cf2VarArr, cf2VarArr.length * 2);
        }
        cf2[] cf2VarArr2 = this.f3640e;
        int i = this.f3641f;
        cf2VarArr2[i] = cf2Var;
        this.f3641f = i + 1;
    }

    /* JADX INFO: renamed from: c */
    public final void m3074c(u96 u96Var, int i) {
        int i2 = this.f3641f + (u96Var.f16848b - i);
        cf2[] cf2VarArr = this.f3640e;
        if (cf2VarArr.length < i2) {
            this.f3640e = (cf2[]) Arrays.copyOf(cf2VarArr, Math.max(cf2VarArr.length * 2, i2));
        }
        while (i < u96Var.f16848b) {
            cf2 cf2Var = ((cf2[]) u96Var.f16849c)[i];
            if (cf2Var != null) {
                cf2[] cf2VarArr2 = this.f3640e;
                int i3 = this.f3641f;
                cf2VarArr2[i3] = cf2Var;
                this.f3641f = i3 + 1;
            }
            i++;
        }
        u96Var.f16848b = 0;
    }
}
