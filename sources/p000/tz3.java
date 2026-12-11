package p000;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class tz3 extends AbstractC2984x1 implements Serializable {
    private static final sz3 Companion = new sz3();

    /* JADX INFO: renamed from: b */
    public static final tz3 f16636b;

    /* JADX INFO: renamed from: a */
    public final tg2 f16637a;

    static {
        tg2.Companion.getClass();
        f16636b = new tz3(tg2.f16090C);
    }

    public tz3() {
        this.f16637a = new tg2();
    }

    @Override // p000.AbstractC2984x1
    /* JADX INFO: renamed from: a */
    public final int mo10214a() {
        return this.f16637a.f16101x;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        return this.f16637a.m10024a(obj) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        collection.getClass();
        this.f16637a.m10026c();
        return super.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f16637a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f16637a.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f16637a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        tg2 tg2Var = this.f16637a;
        tg2Var.getClass();
        return new qg2(tg2Var, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        tg2 tg2Var = this.f16637a;
        tg2Var.m10026c();
        int iM10030g = tg2Var.m10030g(obj);
        if (iM10030g < 0) {
            return false;
        }
        tg2Var.m10034k(iM10030g);
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        this.f16637a.m10026c();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        this.f16637a.m10026c();
        return super.retainAll(collection);
    }

    public tz3(tg2 tg2Var) {
        tg2Var.getClass();
        this.f16637a = tg2Var;
    }
}
