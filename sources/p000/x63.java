package p000;

import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class x63 extends AbstractC1340e1 implements RandomAccess {
    public static final w63 Companion = new w63();

    /* JADX INFO: renamed from: a */
    public final C1545hu[] f18741a;

    /* JADX INFO: renamed from: b */
    public final int[] f18742b;

    public x63(C1545hu[] c1545huArr, int[] iArr) {
        this.f18741a = c1545huArr;
        this.f18742b = iArr;
    }

    @Override // p000.AbstractC2815t
    /* JADX INFO: renamed from: a */
    public final int mo2843a() {
        return this.f18741a.length;
    }

    @Override // p000.AbstractC2815t, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C1545hu) {
            return super.contains((C1545hu) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return this.f18741a[i];
    }

    @Override // p000.AbstractC1340e1, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C1545hu) {
            return super.indexOf((C1545hu) obj);
        }
        return -1;
    }

    @Override // p000.AbstractC1340e1, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C1545hu) {
            return super.lastIndexOf((C1545hu) obj);
        }
        return -1;
    }
}
