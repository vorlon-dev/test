package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class yq2 extends ar2 implements p42 {
    @Override // p000.AbstractC1287cv
    public c42 computeReflected() {
        fm3.f5138a.getClass();
        return this;
    }

    @Override // p000.p42
    public Object getDelegate(Object obj) {
        return ((yq2) getReflected()).getDelegate(obj);
    }

    @Override // p000.p42
    /* JADX INFO: renamed from: getGetter, reason: collision with other method in class */
    public o42 mo12285getGetter() {
        ((yq2) getReflected()).mo12285getGetter();
        return null;
    }

    /* JADX INFO: renamed from: getSetter, reason: collision with other method in class */
    public m42 m12286getSetter() {
        ((yq2) getReflected()).m12286getSetter();
        return null;
    }

    @Override // p000.n91
    public Object invoke(Object obj) {
        return get(obj);
    }

    public /* bridge */ /* synthetic */ n42 getGetter() {
        mo12285getGetter();
        return null;
    }

    public /* bridge */ /* synthetic */ l42 getSetter() {
        m12286getSetter();
        return null;
    }
}
