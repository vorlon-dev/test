package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ol5 extends mk5 {

    /* JADX INFO: renamed from: c */
    public final transient Object f12773c;

    public ol5(Object obj) {
        this.f12773c = obj;
    }

    @Override // p000.lj5
    /* JADX INFO: renamed from: a */
    public final int mo4962a(Object[] objArr) {
        objArr[0] = this.f12773c;
        return 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f12773c.equals(obj);
    }

    @Override // p000.mk5, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f12773c.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new vk5(this.f12773c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return n32.m7633i("[", this.f12773c.toString(), "]");
    }
}
