package p000;

import java.util.ListIterator;

/* JADX INFO: renamed from: c1 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0502c1 extends C0455b1 implements ListIterator {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC1340e1 f1935d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0502c1(AbstractC1340e1 abstractC1340e1, int i) {
        super(abstractC1340e1, 0);
        this.f1935d = abstractC1340e1;
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        int iMo2843a = abstractC1340e1.mo2843a();
        c0003a1.getClass();
        C0003a1.m8c(i, iMo2843a);
        this.f1244b = i;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f1244b > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f1244b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            qg1.m9207o();
            return null;
        }
        int i = this.f1244b - 1;
        this.f1244b = i;
        return this.f1935d.get(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f1244b - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
