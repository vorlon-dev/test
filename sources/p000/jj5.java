package p000;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class jj5 extends zi5 {

    /* JADX INFO: renamed from: e */
    public final transient bj5 f8503e;

    /* JADX INFO: renamed from: f */
    public final transient Object[] f8504f;

    /* JADX INFO: renamed from: v */
    public final transient int f8505v;

    public jj5(bj5 bj5Var, Object[] objArr, int i) {
        super(1);
        this.f8503e = bj5Var;
        this.f8504f = objArr;
        this.f8505v = i;
    }

    @Override // p000.m85
    /* JADX INFO: renamed from: b */
    public final int mo3123b(Object[] objArr) {
        id5 gj5Var = this.f20569d;
        if (gj5Var == null) {
            gj5Var = new gj5(this);
            this.f20569d = gj5Var;
        }
        return gj5Var.mo3123b(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        return value != null && value.equals(this.f8503e.get(key));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        id5 gj5Var = this.f20569d;
        if (gj5Var == null) {
            gj5Var = new gj5(this);
            this.f20569d = gj5Var;
        }
        return (zf5) gj5Var.listIterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f8505v;
    }
}
