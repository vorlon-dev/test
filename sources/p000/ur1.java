package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ur1 extends xr1 {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f17142d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ vr1 f17143e;

    public /* synthetic */ ur1(vr1 vr1Var, int i) {
        this.f17142d = i;
        this.f17143e = vr1Var;
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: b */
    public final int mo1579b(int i, Object[] objArr) {
        return mo1612a().mo1579b(i, objArr);
    }

    @Override // p000.br1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int i = this.f17142d;
        vr1 vr1Var = this.f17143e;
        switch (i) {
            case 0:
                if (obj instanceof k13) {
                    k13 k13Var = (k13) obj;
                    if (k13Var.m6652a() > 0) {
                        if (((an3) vr1Var).f443e.m7037b(k13Var.f8848a) == k13Var.m6652a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((an3) vr1Var).contains(obj);
        }
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: f */
    public final boolean mo425f() {
        switch (this.f17142d) {
            case 0:
                return false;
            default:
                return true;
        }
    }

    @Override // p000.br1
    /* JADX INFO: renamed from: g */
    public final mo4 iterator() {
        return mo1612a().listIterator(0);
    }

    @Override // p000.xr1, java.util.Collection, java.util.Set
    public int hashCode() {
        switch (this.f17142d) {
            case 0:
                return this.f17143e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // p000.xr1
    /* JADX INFO: renamed from: k */
    public final ir1 mo1584k() {
        return new gw1(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i = this.f17142d;
        vr1 vr1Var = this.f17143e;
        switch (i) {
            case 0:
                return vr1Var.mo426h().size();
            default:
                return ((an3) vr1Var).f443e.f9608c;
        }
    }
}
