package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ih1 {

    /* JADX INFO: renamed from: a */
    public final C2714qs f7210a;

    /* JADX INFO: renamed from: c */
    public int f7212c;

    /* JADX INFO: renamed from: e */
    public int f7214e;

    /* JADX INFO: renamed from: b */
    public dg1[] f7211b = new dg1[8];

    /* JADX INFO: renamed from: d */
    public int f7213d = 7;

    public ih1(C2714qs c2714qs) {
        this.f7210a = c2714qs;
    }

    /* JADX INFO: renamed from: a */
    public final void m4938a(dg1 dg1Var) {
        int i;
        int i2 = dg1Var.f3660c;
        if (i2 > 4096) {
            Arrays.fill(this.f7211b, (Object) null);
            this.f7213d = this.f7211b.length - 1;
            this.f7212c = 0;
            this.f7214e = 0;
            return;
        }
        int i3 = (this.f7214e + i2) - 4096;
        if (i3 > 0) {
            int length = this.f7211b.length - 1;
            int i4 = 0;
            while (true) {
                i = this.f7213d;
                if (length < i || i3 <= 0) {
                    break;
                }
                int i5 = this.f7211b[length].f3660c;
                i3 -= i5;
                this.f7214e -= i5;
                this.f7212c--;
                i4++;
                length--;
            }
            dg1[] dg1VarArr = this.f7211b;
            int i6 = i + 1;
            System.arraycopy(dg1VarArr, i6, dg1VarArr, i6 + i4, this.f7212c);
            this.f7213d += i4;
        }
        int i7 = this.f7212c + 1;
        dg1[] dg1VarArr2 = this.f7211b;
        if (i7 > dg1VarArr2.length) {
            dg1[] dg1VarArr3 = new dg1[dg1VarArr2.length * 2];
            System.arraycopy(dg1VarArr2, 0, dg1VarArr3, dg1VarArr2.length, dg1VarArr2.length);
            this.f7213d = this.f7211b.length - 1;
            this.f7211b = dg1VarArr3;
        }
        int i8 = this.f7213d;
        this.f7213d = i8 - 1;
        this.f7211b[i8] = dg1Var;
        this.f7212c++;
        this.f7214e += i2;
    }

    /* JADX INFO: renamed from: b */
    public final void m4939b(C1545hu c1545hu) {
        m4940c(c1545hu.mo3213d(), 127, 0);
        this.f7210a.m9336b0(c1545hu);
    }

    /* JADX INFO: renamed from: c */
    public final void m4940c(int i, int i2, int i3) {
        C2714qs c2714qs = this.f7210a;
        if (i < i2) {
            c2714qs.m9337c0(i | i3);
            return;
        }
        c2714qs.m9337c0(i3 | i2);
        int i4 = i - i2;
        while (i4 >= 128) {
            c2714qs.m9337c0(128 | (i4 & 127));
            i4 >>>= 7;
        }
        c2714qs.m9337c0(i4);
    }
}
