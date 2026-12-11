package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class o10 implements fa0, Serializable {

    /* JADX INFO: renamed from: a */
    public final fa0 f11531a;

    /* JADX INFO: renamed from: b */
    public final da0 f11532b;

    public o10(da0 da0Var, fa0 fa0Var) {
        fa0Var.getClass();
        da0Var.getClass();
        this.f11531a = fa0Var;
        this.f11532b = da0Var;
    }

    public final boolean equals(Object obj) {
        boolean zM7903b;
        if (this == obj) {
            return true;
        }
        if (obj instanceof o10) {
            o10 o10Var = (o10) obj;
            int i = 2;
            o10 o10Var2 = o10Var;
            int i2 = 2;
            while (true) {
                fa0 fa0Var = o10Var2.f11531a;
                o10Var2 = fa0Var instanceof o10 ? (o10) fa0Var : null;
                if (o10Var2 == null) {
                    break;
                }
                i2++;
            }
            o10 o10Var3 = this;
            while (true) {
                fa0 fa0Var2 = o10Var3.f11531a;
                o10Var3 = fa0Var2 instanceof o10 ? (o10) fa0Var2 : null;
                if (o10Var3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    da0 da0Var = this.f11532b;
                    if (!nz1.m7903b(o10Var.get(da0Var.getKey()), da0Var)) {
                        zM7903b = false;
                        break;
                    }
                    fa0 fa0Var3 = this.f11531a;
                    if (!(fa0Var3 instanceof o10)) {
                        fa0Var3.getClass();
                        da0 da0Var2 = (da0) fa0Var3;
                        zM7903b = nz1.m7903b(o10Var.get(da0Var2.getKey()), da0Var2);
                        break;
                    }
                    this = (o10) fa0Var3;
                }
                if (zM7903b) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000.fa0
    public final Object fold(Object obj, ba1 ba1Var) {
        return ba1Var.invoke(this.f11531a.fold(obj, ba1Var), this.f11532b);
    }

    @Override // p000.fa0
    public final da0 get(ea0 ea0Var) {
        ea0Var.getClass();
        while (true) {
            da0 da0Var = this.f11532b.get(ea0Var);
            if (da0Var != null) {
                return da0Var;
            }
            fa0 fa0Var = this.f11531a;
            if (!(fa0Var instanceof o10)) {
                return fa0Var.get(ea0Var);
            }
            this = (o10) fa0Var;
        }
    }

    public final int hashCode() {
        return this.f11532b.hashCode() + this.f11531a.hashCode();
    }

    @Override // p000.fa0
    public final fa0 minusKey(ea0 ea0Var) {
        ea0Var.getClass();
        da0 da0Var = this.f11532b;
        da0 da0Var2 = da0Var.get(ea0Var);
        fa0 fa0Var = this.f11531a;
        if (da0Var2 != null) {
            return fa0Var;
        }
        fa0 fa0VarMinusKey = fa0Var.minusKey(ea0Var);
        if (fa0VarMinusKey == fa0Var) {
            return this;
        }
        return fa0VarMinusKey == jr0.f8629a ? da0Var : new o10(da0Var, fa0VarMinusKey);
    }

    @Override // p000.fa0
    public final fa0 plus(fa0 fa0Var) {
        fa0Var.getClass();
        return fa0Var == jr0.f8629a ? this : (fa0) fa0Var.fold(this, new C2996xd(10));
    }

    public final String toString() {
        return ba0.m1379r(new StringBuilder("["), (String) fold("", new C2996xd(6)), ']');
    }
}
