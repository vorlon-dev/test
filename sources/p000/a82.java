package p000;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class a82 extends AbstractC2941w1 implements RandomAccess, Serializable {
    private static final z72 Companion = new z72();

    /* JADX INFO: renamed from: d */
    public static final a82 f146d;

    /* JADX INFO: renamed from: a */
    public Object[] f147a;

    /* JADX INFO: renamed from: b */
    public int f148b;

    /* JADX INFO: renamed from: c */
    public boolean f149c;

    static {
        a82 a82Var = new a82(0);
        a82Var.f149c = true;
        f146d = a82Var;
    }

    public a82(int i) {
        if (i >= 0) {
            this.f147a = new Object[i];
        } else {
            C0522cg.m1952l("capacity must be non-negative.");
            throw null;
        }
    }

    @Override // p000.AbstractC2941w1
    /* JADX INFO: renamed from: a */
    public final int mo213a() {
        return this.f148b;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        m217f();
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        int i2 = this.f148b;
        c0003a1.getClass();
        C0003a1.m8c(i, i2);
        ((AbstractList) this).modCount++;
        m218g(i, 1);
        this.f147a[i] = obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        m217f();
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        int i2 = this.f148b;
        c0003a1.getClass();
        C0003a1.m8c(i, i2);
        int size = collection.size();
        m215d(i, collection, size);
        return size > 0;
    }

    @Override // p000.AbstractC2941w1
    /* JADX INFO: renamed from: b */
    public final Object mo214b(int i) {
        m217f();
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        int i2 = this.f148b;
        c0003a1.getClass();
        C0003a1.m7b(i, i2);
        return m219h(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m217f();
        m220i(0, this.f148b);
    }

    /* JADX INFO: renamed from: d */
    public final void m215d(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        m218g(i, i2);
        Iterator it = collection.iterator();
        for (int i3 = 0; i3 < i2; i3++) {
            this.f147a[i + i3] = it.next();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m216e(int i, Object obj) {
        ((AbstractList) this).modCount++;
        m218g(i, 1);
        this.f147a[i] = obj;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f147a;
            int i = this.f148b;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (nz1.m7903b(objArr[i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m217f() {
        if (this.f149c) {
            qg1.m9196d();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m218g(int i, int i2) {
        int i3 = this.f148b + i2;
        if (i3 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f147a;
        if (i3 > objArr.length) {
            C0003a1 c0003a1 = AbstractC1340e1.Companion;
            int length = objArr.length;
            c0003a1.getClass();
            int iM10e = C0003a1.m10e(length, i3);
            Object[] objArr2 = this.f147a;
            objArr2.getClass();
            this.f147a = Arrays.copyOf(objArr2, iM10e);
        }
        Object[] objArr3 = this.f147a;
        AbstractC2606oe.m8088i(i + i2, i, this.f148b, objArr3, objArr3);
        this.f148b += i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        int i2 = this.f148b;
        c0003a1.getClass();
        C0003a1.m7b(i, i2);
        return this.f147a[i];
    }

    /* JADX INFO: renamed from: h */
    public final Object m219h(int i) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.f147a;
        Object obj = objArr[i];
        AbstractC2606oe.m8088i(i, i + 1, this.f148b, objArr, objArr);
        Object[] objArr2 = this.f147a;
        int i2 = this.f148b - 1;
        objArr2.getClass();
        objArr2[i2] = null;
        this.f148b--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.f147a;
        int i = this.f148b;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final void m220i(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.f147a;
        AbstractC2606oe.m8088i(i, i + i2, this.f148b, objArr, objArr);
        Object[] objArr2 = this.f147a;
        int i3 = this.f148b;
        q65.m9092t(objArr2, i3 - i2, i3);
        this.f148b -= i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i = 0; i < this.f148b; i++) {
            if (nz1.m7903b(this.f147a[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f148b == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    /* JADX INFO: renamed from: j */
    public final int m221j(int i, int i2, Collection collection, boolean z) {
        Object[] objArr;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            objArr = this.f147a;
            if (i3 >= i2) {
                break;
            }
            int i5 = i + i3;
            if (collection.contains(objArr[i5]) == z) {
                Object[] objArr2 = this.f147a;
                i3++;
                objArr2[i4 + i] = objArr2[i5];
                i4++;
            } else {
                i3++;
            }
        }
        int i6 = i2 - i4;
        AbstractC2606oe.m8088i(i + i4, i2 + i, this.f148b, objArr, objArr);
        Object[] objArr3 = this.f147a;
        int i7 = this.f148b;
        q65.m9092t(objArr3, i7 - i6, i7);
        if (i6 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f148b -= i6;
        return i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i = this.f148b - 1; i >= 0; i--) {
            if (nz1.m7903b(this.f147a[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        int i2 = this.f148b;
        c0003a1.getClass();
        C0003a1.m8c(i, i2);
        return new x72(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m217f();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            mo214b(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        m217f();
        return m221j(0, this.f148b, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        m217f();
        return m221j(0, this.f148b, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m217f();
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        int i2 = this.f148b;
        c0003a1.getClass();
        C0003a1.m7b(i, i2);
        Object[] objArr = this.f147a;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        int i3 = this.f148b;
        c0003a1.getClass();
        C0003a1.m9d(i, i2, i3);
        return new y72(this.f147a, i, i2 - i, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i = this.f148b;
        Object[] objArr2 = this.f147a;
        if (length < i) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, 0, i, objArr.getClass());
            objArrCopyOfRange.getClass();
            return objArrCopyOfRange;
        }
        AbstractC2606oe.m8088i(0, 0, i, objArr2, objArr);
        int i2 = this.f148b;
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return q65.m9077e(this.f147a, 0, this.f148b, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m217f();
        int i = this.f148b;
        ((AbstractList) this).modCount++;
        m218g(i, 1);
        this.f147a[i] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        m217f();
        int size = collection.size();
        m215d(this.f148b, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return AbstractC2606oe.m8099o(this.f147a, 0, this.f148b);
    }
}
