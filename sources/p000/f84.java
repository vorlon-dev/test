package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class f84 implements qw3, yo0 {

    /* JADX INFO: renamed from: a */
    public final qw3 f4884a;

    /* JADX INFO: renamed from: b */
    public final int f4885b;

    /* JADX INFO: renamed from: c */
    public final int f4886c;

    public f84(qw3 qw3Var, int i, int i2) {
        qw3Var.getClass();
        this.f4884a = qw3Var;
        this.f4885b = i;
        this.f4886c = i2;
        if (i < 0) {
            C0522cg.m1951k(n32.m7629e(i, "startIndex should be non-negative, but is "));
            throw null;
        }
        if (i2 < 0) {
            C0522cg.m1951k(n32.m7629e(i2, "endIndex should be non-negative, but is "));
            throw null;
        }
        if (i2 >= i) {
            return;
        }
        C0522cg.m1951k(n32.m7628d(i2, i, "endIndex should be not less than startIndex, but was ", " < "));
        throw null;
    }

    @Override // p000.yo0
    /* JADX INFO: renamed from: a */
    public final qw3 mo3571a(int i) {
        int i2 = this.f4886c;
        int i3 = this.f4885b;
        return i >= i2 - i3 ? or0.f12860a : new f84(this.f4884a, i3 + i, i2);
    }

    @Override // p000.yo0
    /* JADX INFO: renamed from: b */
    public final qw3 mo3572b(int i) {
        int i2 = this.f4886c;
        int i3 = this.f4885b;
        return i >= i2 - i3 ? this : new f84(this.f4884a, i3, i + i3);
    }

    @Override // p000.qw3
    public final Iterator iterator() {
        return new mb1(this);
    }
}
