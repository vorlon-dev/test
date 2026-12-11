package p000;

import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class n75 extends AbstractSet {

    /* JADX INFO: renamed from: a */
    public final int f11014a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ p75 f11015b;

    public n75(p75 p75Var, int i) {
        this.f11015b = p75Var;
        this.f11014a = i;
    }

    /* JADX INFO: renamed from: a */
    public final int m7679a() {
        int i = this.f11014a;
        if (i == -1) {
            return 0;
        }
        return this.f11015b.f13208b[i];
    }

    /* JADX INFO: renamed from: b */
    public final int m7680b() {
        return this.f11015b.f13208b[this.f11014a + 1];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return Arrays.binarySearch(this.f11015b.f13207a, m7679a(), m7680b(), obj, this.f11014a == -1 ? p75.f13206f : s75.f15237b) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C2362je(this, 2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return m7680b() - m7679a();
    }
}
