package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ps3 extends qs3 implements Iterator {

    /* JADX INFO: renamed from: a */
    public os3 f13610a;

    /* JADX INFO: renamed from: b */
    public boolean f13611b = true;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ rs3 f13612c;

    public ps3(rs3 rs3Var) {
        this.f13612c = rs3Var;
    }

    @Override // p000.qs3
    /* JADX INFO: renamed from: a */
    public final void mo7825a(os3 os3Var) {
        os3 os3Var2 = this.f13610a;
        if (os3Var == os3Var2) {
            os3 os3Var3 = os3Var2.f12893d;
            this.f13610a = os3Var3;
            this.f13611b = os3Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f13611b) {
            return this.f13612c.f14988a != null;
        }
        os3 os3Var = this.f13610a;
        return (os3Var == null || os3Var.f12892c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f13611b) {
            this.f13611b = false;
            this.f13610a = this.f13612c.f14988a;
        } else {
            os3 os3Var = this.f13610a;
            this.f13610a = os3Var != null ? os3Var.f12892c : null;
        }
        return this.f13610a;
    }
}
