package p000;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class y72 extends AbstractC2941w1 implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: a */
    public Object[] f19464a;

    /* JADX INFO: renamed from: b */
    public final int f19465b;

    /* JADX INFO: renamed from: c */
    public int f19466c;

    /* JADX INFO: renamed from: d */
    public final y72 f19467d;

    /* JADX INFO: renamed from: e */
    public final a82 f19468e;

    public y72(Object[] objArr, int i, int i2, y72 y72Var, a82 a82Var) {
        objArr.getClass();
        a82Var.getClass();
        this.f19464a = objArr;
        this.f19465b = i;
        this.f19466c = i2;
        this.f19467d = y72Var;
        this.f19468e = a82Var;
        ((AbstractList) this).modCount = ((AbstractList) a82Var).modCount;
    }

    @Override // p000.AbstractC2941w1
    /* JADX INFO: renamed from: a */
    public final int mo213a() {
        m11526f();
        return this.f19466c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        m11527g();
        m11526f();
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        int i2 = this.f19466c;
        c0003a1.getClass();
        C0003a1.m8c(i, i2);
        m11525e(this.f19465b + i, obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        m11527g();
        m11526f();
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        int i2 = this.f19466c;
        c0003a1.getClass();
        C0003a1.m8c(i, i2);
        int size = collection.size();
        m11524d(this.f19465b + i, collection, size);
        return size > 0;
    }

    @Override // p000.AbstractC2941w1
    /* JADX INFO: renamed from: b */
    public final Object mo214b(int i) {
        m11527g();
        m11526f();
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        int i2 = this.f19466c;
        c0003a1.getClass();
        C0003a1.m7b(i, i2);
        return m11528h(this.f19465b + i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m11527g();
        m11526f();
        m11529i(this.f19465b, this.f19466c);
    }

    /* JADX INFO: renamed from: d */
    public final void m11524d(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        a82 a82Var = this.f19468e;
        y72 y72Var = this.f19467d;
        if (y72Var != null) {
            y72Var.m11524d(i, collection, i2);
        } else {
            a82 a82Var2 = a82.f146d;
            a82Var.m215d(i, collection, i2);
        }
        this.f19464a = a82Var.f147a;
        this.f19466c += i2;
    }

    /* JADX INFO: renamed from: e */
    public final void m11525e(int i, Object obj) {
        ((AbstractList) this).modCount++;
        a82 a82Var = this.f19468e;
        y72 y72Var = this.f19467d;
        if (y72Var != null) {
            y72Var.m11525e(i, obj);
        } else {
            a82 a82Var2 = a82.f146d;
            a82Var.m216e(i, obj);
        }
        this.f19464a = a82Var.f147a;
        this.f19466c++;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        m11526f();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f19464a;
            int i = this.f19466c;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (nz1.m7903b(objArr[this.f19465b + i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m11526f() {
        if (((AbstractList) this.f19468e).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m11527g() {
        if (this.f19468e.f149c) {
            qg1.m9196d();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        m11526f();
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        int i2 = this.f19466c;
        c0003a1.getClass();
        C0003a1.m7b(i, i2);
        return this.f19464a[this.f19465b + i];
    }

    /* JADX INFO: renamed from: h */
    public final Object m11528h(int i) {
        Object objM219h;
        ((AbstractList) this).modCount++;
        y72 y72Var = this.f19467d;
        if (y72Var != null) {
            objM219h = y72Var.m11528h(i);
        } else {
            a82 a82Var = a82.f146d;
            objM219h = this.f19468e.m219h(i);
        }
        this.f19466c--;
        return objM219h;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        m11526f();
        Object[] objArr = this.f19464a;
        int i = this.f19466c;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[this.f19465b + i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final void m11529i(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        y72 y72Var = this.f19467d;
        if (y72Var != null) {
            y72Var.m11529i(i, i2);
        } else {
            a82 a82Var = a82.f146d;
            this.f19468e.m220i(i, i2);
        }
        this.f19466c -= i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        m11526f();
        for (int i = 0; i < this.f19466c; i++) {
            if (nz1.m7903b(this.f19464a[this.f19465b + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        m11526f();
        return this.f19466c == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    /* JADX INFO: renamed from: j */
    public final int m11530j(int i, int i2, Collection collection, boolean z) {
        int iM221j;
        y72 y72Var = this.f19467d;
        if (y72Var != null) {
            iM221j = y72Var.m11530j(i, i2, collection, z);
        } else {
            a82 a82Var = a82.f146d;
            iM221j = this.f19468e.m221j(i, i2, collection, z);
        }
        if (iM221j > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f19466c -= iM221j;
        return iM221j;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        m11526f();
        for (int i = this.f19466c - 1; i >= 0; i--) {
            if (nz1.m7903b(this.f19464a[this.f19465b + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        m11526f();
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        int i2 = this.f19466c;
        c0003a1.getClass();
        C0003a1.m8c(i, i2);
        return new x72(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m11527g();
        m11526f();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            mo214b(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        m11527g();
        m11526f();
        return m11530j(this.f19465b, this.f19466c, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        m11527g();
        m11526f();
        return m11530j(this.f19465b, this.f19466c, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m11527g();
        m11526f();
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        int i2 = this.f19466c;
        c0003a1.getClass();
        C0003a1.m7b(i, i2);
        Object[] objArr = this.f19464a;
        int i3 = this.f19465b + i;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        int i3 = this.f19466c;
        c0003a1.getClass();
        C0003a1.m9d(i, i2, i3);
        return new y72(this.f19464a, this.f19465b + i, i2 - i, this, this.f19468e);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        m11526f();
        int length = objArr.length;
        int i = this.f19466c;
        Object[] objArr2 = this.f19464a;
        int i2 = this.f19465b;
        if (length < i) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, i2, i + i2, objArr.getClass());
            objArrCopyOfRange.getClass();
            return objArrCopyOfRange;
        }
        AbstractC2606oe.m8088i(0, i2, i + i2, objArr2, objArr);
        int i3 = this.f19466c;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        m11526f();
        return q65.m9077e(this.f19464a, this.f19465b, this.f19466c, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m11527g();
        m11526f();
        m11525e(this.f19465b + this.f19466c, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        m11527g();
        m11526f();
        int size = collection.size();
        m11524d(this.f19465b + this.f19466c, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        m11526f();
        Object[] objArr = this.f19464a;
        int i = this.f19466c;
        int i2 = this.f19465b;
        return AbstractC2606oe.m8099o(objArr, i2, i + i2);
    }
}
