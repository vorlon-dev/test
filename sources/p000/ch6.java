package p000;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ch6 extends l65 {

    /* JADX INFO: renamed from: b */
    public final g36 f2261b;

    /* JADX INFO: renamed from: c */
    public final g36 f2262c;

    /* JADX INFO: renamed from: d */
    public final int[] f2263d;

    /* JADX INFO: renamed from: e */
    public final int f2264e;

    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    public ch6(g36 g36Var, g36 g36Var2) {
        this.f2261b = g36Var;
        this.f2262c = g36Var2;
        int iMo4043v = g36Var2.mo4043v();
        if (!(iMo4043v <= 28)) {
            C0522cg.m1952l("metadata size too large");
            throw null;
        }
        int[] iArr = new int[iMo4043v];
        this.f2263d = iArr;
        long j = 0;
        int i = 0;
        int i2 = 0;
        while (i < iMo4043v) {
            if6 if6VarM1973d = m1973d(i);
            long j2 = if6VarM1973d.f7182e | j;
            if (j2 == j) {
                int i3 = 0;
                while (true) {
                    if (i3 >= i2) {
                        i3 = -1;
                        break;
                    } else if (if6VarM1973d.equals(m1973d(iArr[i3] & 31))) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i3 != -1) {
                    iArr[i3] = if6VarM1973d.f7180c ? iArr[i3] | (1 << (i + 4)) : i;
                } else {
                    iArr[i2] = i;
                    i2++;
                }
            } else {
                iArr[i2] = i;
                i2++;
            }
            i++;
            j = j2;
        }
        this.f2264e = i2;
    }

    @Override // p000.l65
    /* JADX INFO: renamed from: a */
    public final void mo1970a(by3 by3Var, mg6 mg6Var) {
        for (int i = 0; i < this.f2264e; i++) {
            int i2 = this.f2263d[i];
            if6 if6VarM1973d = m1973d(i2 & 31);
            if (if6VarM1973d.f7180c) {
                by3Var.m1684C(if6VarM1973d, new ah6(this, if6VarM1973d, i2), mg6Var);
            } else {
                g36 g36Var = this.f2261b;
                int iMo4043v = g36Var.mo4043v();
                if (i2 >= iMo4043v) {
                    g36Var = this.f2262c;
                    i2 -= iMo4043v;
                }
                by3Var.m1709z(if6VarM1973d, if6VarM1973d.f7179b.cast(g36Var.mo4041D(i2)), mg6Var);
            }
        }
    }

    @Override // p000.l65
    /* JADX INFO: renamed from: b */
    public final int mo1971b() {
        return this.f2264e;
    }

    @Override // p000.l65
    /* JADX INFO: renamed from: c */
    public final Set mo1972c() {
        return new C0474be(this, 3);
    }

    /* JADX INFO: renamed from: d */
    public final if6 m1973d(int i) {
        g36 g36Var = this.f2261b;
        int iMo4043v = g36Var.mo4043v();
        return i >= iMo4043v ? this.f2262c.mo4040C(i - iMo4043v) : g36Var.mo4040C(i);
    }
}
