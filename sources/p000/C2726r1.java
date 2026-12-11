package p000;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: r1 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class C2726r1 extends AbstractCollection implements List {

    /* JADX INFO: renamed from: a */
    public final Object f14509a;

    /* JADX INFO: renamed from: b */
    public Collection f14510b;

    /* JADX INFO: renamed from: c */
    public final C2726r1 f14511c;

    /* JADX INFO: renamed from: d */
    public final Collection f14512d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC1411f1 f14513e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AbstractC1411f1 f14514f;

    public C2726r1(AbstractC1411f1 abstractC1411f1, Object obj, List list, C2726r1 c2726r1) {
        this.f14514f = abstractC1411f1;
        this.f14513e = abstractC1411f1;
        this.f14509a = obj;
        this.f14510b = list;
        this.f14511c = c2726r1;
        this.f14512d = c2726r1 == null ? null : c2726r1.f14510b;
    }

    /* JADX INFO: renamed from: a */
    public final void m9435a() {
        C2726r1 c2726r1 = this.f14511c;
        if (c2726r1 != null) {
            c2726r1.m9435a();
        } else {
            this.f14513e.f4724e.put(this.f14509a, this.f14510b);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m9436b();
        boolean zIsEmpty = this.f14510b.isEmpty();
        boolean zAdd = this.f14510b.add(obj);
        if (zAdd) {
            this.f14513e.f4725f++;
            if (zIsEmpty) {
                m9435a();
            }
        }
        return zAdd;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.f14510b).addAll(i, collection);
        if (zAddAll) {
            this.f14514f.f4725f += this.f14510b.size() - size;
            if (size == 0) {
                m9435a();
            }
        }
        return zAddAll;
    }

    /* JADX INFO: renamed from: b */
    public final void m9436b() {
        Collection collection;
        C2726r1 c2726r1 = this.f14511c;
        if (c2726r1 != null) {
            c2726r1.m9436b();
            if (c2726r1.f14510b != this.f14512d) {
                throw new ConcurrentModificationException();
            }
        } else {
            if (!this.f14510b.isEmpty() || (collection = (Collection) this.f14513e.f4724e.get(this.f14509a)) == null) {
                return;
            }
            this.f14510b = collection;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m9437c() {
        C2726r1 c2726r1 = this.f14511c;
        if (c2726r1 != null) {
            c2726r1.m9437c();
        } else if (this.f14510b.isEmpty()) {
            this.f14513e.f4724e.remove(this.f14509a);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.f14510b.clear();
        this.f14513e.f4725f -= size;
        m9437c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        m9436b();
        return this.f14510b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        m9436b();
        return this.f14510b.containsAll(collection);
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        m9436b();
        return this.f14510b.equals(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        m9436b();
        return ((List) this.f14510b).get(i);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        m9436b();
        return this.f14510b.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        m9436b();
        return ((List) this.f14510b).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        m9436b();
        return new C1553i1(this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        m9436b();
        return ((List) this.f14510b).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        m9436b();
        return new C2681q1(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m9436b();
        boolean zRemove = this.f14510b.remove(obj);
        if (zRemove) {
            this.f14513e.f4725f--;
            m9437c();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.f14510b.removeAll(collection);
        if (zRemoveAll) {
            this.f14513e.f4725f += this.f14510b.size() - size;
            m9437c();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.f14510b.retainAll(collection);
        if (zRetainAll) {
            this.f14513e.f4725f += this.f14510b.size() - size;
            m9437c();
        }
        return zRetainAll;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        m9436b();
        return ((List) this.f14510b).set(i, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        m9436b();
        return this.f14510b.size();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        m9436b();
        List listSubList = ((List) this.f14510b).subList(i, i2);
        C2726r1 c2726r1 = this.f14511c;
        if (c2726r1 == null) {
            c2726r1 = this;
        }
        boolean z = listSubList instanceof RandomAccess;
        AbstractC1411f1 abstractC1411f1 = this.f14514f;
        Object obj = this.f14509a;
        return z ? new C2546n1(abstractC1411f1, obj, listSubList, c2726r1) : new C2726r1(abstractC1411f1, obj, listSubList, c2726r1);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        m9436b();
        return this.f14510b.toString();
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        m9436b();
        return new C2681q1(this, i);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        m9436b();
        Object objRemove = ((List) this.f14510b).remove(i);
        this.f14514f.f4725f--;
        m9437c();
        return objRemove;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        m9436b();
        boolean zIsEmpty = this.f14510b.isEmpty();
        ((List) this.f14510b).add(i, obj);
        this.f14514f.f4725f++;
        if (zIsEmpty) {
            m9435a();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.f14510b.addAll(collection);
        if (zAddAll) {
            this.f14513e.f4725f += this.f14510b.size() - size;
            if (size == 0) {
                m9435a();
            }
        }
        return zAddAll;
    }
}
