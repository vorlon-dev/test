package p000;

import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vr1 extends br1 implements Collection {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f17837d = 0;

    /* JADX INFO: renamed from: b */
    public transient um3 f17838b;

    /* JADX INFO: renamed from: c */
    public transient xr1 f17839c;

    @Override // p000.br1
    /* JADX INFO: renamed from: a */
    public final ir1 mo1612a() {
        um3 um3Var = this.f17838b;
        if (um3Var != null) {
            return um3Var;
        }
        ir1 ir1VarMo1612a = super.mo1612a();
        this.f17838b = (um3) ir1VarMo1612a;
        return ir1VarMo1612a;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: b */
    public final int mo1579b(int i, Object[] objArr) {
        mo4 it = m10713i().iterator();
        while (it.hasNext()) {
            k13 k13Var = (k13) it.next();
            Arrays.fill(objArr, i, k13Var.m6652a() + i, k13Var.f8848a);
            i += k13Var.m6652a();
        }
        return i;
    }

    @Override // p000.br1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return ((an3) this).f443e.m7037b(obj) > 0;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vr1)) {
            return false;
        }
        vr1 vr1Var = (vr1) obj;
        an3 an3Var = (an3) this;
        if (an3Var.f444f != ((an3) vr1Var).f444f || m10713i().size() != vr1Var.m10713i().size()) {
            return false;
        }
        for (k13 k13Var : vr1Var.m10713i()) {
            if (an3Var.f443e.m7037b(k13Var.f8848a) != k13Var.m6652a()) {
                return false;
            }
        }
        return true;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: g */
    public final mo4 iterator() {
        return new sr1(m10713i().iterator());
    }

    /* JADX INFO: renamed from: h */
    public abstract xr1 mo426h();

    @Override // java.util.Collection
    public final int hashCode() {
        return oq4.m8610t(m10713i());
    }

    /* JADX INFO: renamed from: i */
    public final xr1 m10713i() {
        xr1 ur1Var = this.f17839c;
        if (ur1Var == null) {
            ur1Var = isEmpty() ? bn3.f1643y : new ur1(this, 0);
            this.f17839c = ur1Var;
        }
        return ur1Var;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return m10713i().toString();
    }
}
