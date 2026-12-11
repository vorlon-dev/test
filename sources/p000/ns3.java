package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ns3 extends qs3 implements Iterator {

    /* JADX INFO: renamed from: a */
    public os3 f11348a;

    /* JADX INFO: renamed from: b */
    public os3 f11349b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f11350c;

    public ns3(os3 os3Var, os3 os3Var2, int i) {
        this.f11350c = i;
        this.f11348a = os3Var2;
        this.f11349b = os3Var;
    }

    @Override // p000.qs3
    /* JADX INFO: renamed from: a */
    public final void mo7825a(os3 os3Var) {
        os3 os3Var2;
        os3 os3VarM7826b = null;
        if (this.f11348a == os3Var && os3Var == this.f11349b) {
            this.f11349b = null;
            this.f11348a = null;
        }
        os3 os3Var3 = this.f11348a;
        if (os3Var3 == os3Var) {
            switch (this.f11350c) {
                case 0:
                    os3Var2 = os3Var3.f12893d;
                    break;
                default:
                    os3Var2 = os3Var3.f12892c;
                    break;
            }
            this.f11348a = os3Var2;
        }
        os3 os3Var4 = this.f11349b;
        if (os3Var4 == os3Var) {
            os3 os3Var5 = this.f11348a;
            if (os3Var4 != os3Var5 && os3Var5 != null) {
                os3VarM7826b = m7826b(os3Var4);
            }
            this.f11349b = os3VarM7826b;
        }
    }

    /* JADX INFO: renamed from: b */
    public final os3 m7826b(os3 os3Var) {
        switch (this.f11350c) {
            case 0:
                return os3Var.f12892c;
            default:
                return os3Var.f12893d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11349b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        os3 os3Var = this.f11349b;
        os3 os3Var2 = this.f11348a;
        this.f11349b = (os3Var == os3Var2 || os3Var2 == null) ? null : m7826b(os3Var);
        return os3Var;
    }
}
