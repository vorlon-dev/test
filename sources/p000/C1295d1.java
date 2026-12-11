package p000;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: d1 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1295d1 extends AbstractC1340e1 implements RandomAccess {

    /* JADX INFO: renamed from: a */
    public final AbstractC1340e1 f3360a;

    /* JADX INFO: renamed from: b */
    public final int f3361b;

    /* JADX INFO: renamed from: c */
    public final int f3362c;

    public C1295d1(AbstractC1340e1 abstractC1340e1, int i, int i2) {
        this.f3360a = abstractC1340e1;
        this.f3361b = i;
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        int iMo2843a = abstractC1340e1.mo2843a();
        c0003a1.getClass();
        C0003a1.m9d(i, i2, iMo2843a);
        this.f3362c = i2 - i;
    }

    @Override // p000.AbstractC2815t
    /* JADX INFO: renamed from: a */
    public final int mo2843a() {
        return this.f3362c;
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractC1340e1.Companion.getClass();
        C0003a1.m7b(i, this.f3362c);
        return this.f3360a.get(this.f3361b + i);
    }

    @Override // p000.AbstractC1340e1, java.util.List
    public final List subList(int i, int i2) {
        AbstractC1340e1.Companion.getClass();
        C0003a1.m9d(i, i2, this.f3362c);
        int i3 = this.f3361b;
        return new C1295d1(this.f3360a, i + i3, i3 + i2);
    }
}
