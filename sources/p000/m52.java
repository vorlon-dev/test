package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class m52 extends n52 {
    @Override // p000.l52
    /* JADX INFO: renamed from: d */
    public final boolean mo6383d() {
        return true;
    }

    @Override // p000.n52
    /* JADX INFO: renamed from: e */
    public final n52 mo6683e(Object obj, Object obj2, l52 l52Var, l52 l52Var2) {
        if (obj == null) {
            obj = this.f10977a;
        }
        if (obj2 == null) {
            obj2 = this.f10978b;
        }
        if (l52Var == null) {
            l52Var = this.f10979c;
        }
        if (l52Var2 == null) {
            l52Var2 = this.f10980d;
        }
        return new m52(obj, obj2, l52Var, l52Var2);
    }

    @Override // p000.n52
    /* JADX INFO: renamed from: g */
    public final int mo6684g() {
        return 1;
    }

    @Override // p000.l52
    public final int size() {
        return this.f10980d.size() + this.f10979c.size() + 1;
    }
}
