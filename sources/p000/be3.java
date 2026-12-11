package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class be3 extends AbstractC3070z1 {

    /* JADX INFO: renamed from: a */
    public final d42 f1486a;

    /* JADX INFO: renamed from: b */
    public final w52 f1487b;

    public be3(d42 d42Var) {
        d42Var.getClass();
        this.f1486a = d42Var;
        this.f1487b = tx3.m10190r(i62.f6985a, new C2465le(this, 13));
    }

    @Override // p000.AbstractC3070z1
    /* JADX INFO: renamed from: c */
    public final d42 mo1435c() {
        return this.f1486a;
    }

    @Override // p000.r42
    public final ww3 getDescriptor() {
        return (ww3) this.f1487b.getValue();
    }

    public final String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + this.f1486a + ')';
    }
}
