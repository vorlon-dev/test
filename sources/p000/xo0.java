package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class xo0 implements qw3, yo0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19091a;

    /* JADX INFO: renamed from: b */
    public final qw3 f19092b;

    /* JADX INFO: renamed from: c */
    public final int f19093c;

    public xo0(qw3 qw3Var, int i, int i2) {
        this.f19091a = i2;
        switch (i2) {
            case 1:
                this.f19092b = qw3Var;
                this.f19093c = i;
                if (i >= 0) {
                    return;
                }
                ff0.m3608c(i, "count must be non-negative, but was ");
                throw null;
            default:
                qw3Var.getClass();
                this.f19092b = qw3Var;
                this.f19093c = i;
                if (i >= 0) {
                    return;
                }
                ff0.m3608c(i, "count must be non-negative, but was ");
                throw null;
        }
    }

    @Override // p000.yo0
    /* JADX INFO: renamed from: a */
    public final qw3 mo3571a(int i) {
        int i2 = this.f19091a;
        qw3 qw3Var = this.f19092b;
        int i3 = this.f19093c;
        switch (i2) {
            case 0:
                int i4 = i3 + i;
                return i4 < 0 ? new xo0(this, i, 0) : new xo0(qw3Var, i4, 0);
            default:
                return i >= i3 ? or0.f12860a : new f84(qw3Var, i, i3);
        }
    }

    @Override // p000.yo0
    /* JADX INFO: renamed from: b */
    public final qw3 mo3572b(int i) {
        int i2 = this.f19091a;
        qw3 qw3Var = this.f19092b;
        int i3 = this.f19093c;
        switch (i2) {
            case 0:
                int i4 = i3 + i;
                return i4 < 0 ? new xo0(this, i, 1) : new f84(qw3Var, i3, i4);
            default:
                return i >= i3 ? this : new xo0(qw3Var, i, 1);
        }
    }

    @Override // p000.qw3
    public final Iterator iterator() {
        switch (this.f19091a) {
            case 0:
                return new wo0(this);
            default:
                return new wo0(this, (byte) 0);
        }
    }
}
