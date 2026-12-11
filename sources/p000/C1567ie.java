package p000;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: ie */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1567ie implements Collection, Set, i42 {

    /* JADX INFO: renamed from: a */
    public int[] f7148a;

    /* JADX INFO: renamed from: b */
    public Object[] f7149b;

    /* JADX INFO: renamed from: c */
    public int f7150c;

    public C1567ie(int i) {
        this.f7148a = im4.f7310a;
        this.f7149b = im4.f7311b;
        if (i > 0) {
            this.f7148a = new int[i];
            this.f7149b = new Object[i];
        }
    }

    /* JADX INFO: renamed from: a */
    public final Object m4913a(int i) {
        int i2 = this.f7150c;
        Object[] objArr = this.f7149b;
        Object obj = objArr[i];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i3 = i2 - 1;
        int[] iArr = this.f7148a;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i3) {
                int i4 = i + 1;
                AbstractC2606oe.m8086h(i, i4, i2, iArr, iArr);
                Object[] objArr2 = this.f7149b;
                AbstractC2606oe.m8088i(i, i4, i2, objArr2, objArr2);
            }
            this.f7149b[i3] = null;
        } else {
            int i5 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            int[] iArr2 = new int[i5];
            this.f7148a = iArr2;
            this.f7149b = new Object[i5];
            if (i > 0) {
                AbstractC2606oe.m8094l(i, 6, iArr, iArr2);
                AbstractC2606oe.m8092k(0, i, 6, objArr, this.f7149b);
            }
            if (i < i3) {
                int i6 = i + 1;
                AbstractC2606oe.m8086h(i, i6, i2, iArr, this.f7148a);
                AbstractC2606oe.m8088i(i, i6, i2, objArr, this.f7149b);
            }
        }
        if (i2 != this.f7150c) {
            throw new ConcurrentModificationException();
        }
        this.f7150c = i3;
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i;
        int iM10247E;
        int i2 = this.f7150c;
        if (obj == null) {
            iM10247E = u30.m10247E(this, null, 0);
            i = 0;
        } else {
            int iHashCode = obj.hashCode();
            i = iHashCode;
            iM10247E = u30.m10247E(this, obj, iHashCode);
        }
        if (iM10247E >= 0) {
            return false;
        }
        int i3 = ~iM10247E;
        int[] iArr = this.f7148a;
        if (i2 >= iArr.length) {
            int i4 = 8;
            if (i2 >= 8) {
                i4 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i4 = 4;
            }
            Object[] objArr = this.f7149b;
            int[] iArr2 = new int[i4];
            this.f7148a = iArr2;
            this.f7149b = new Object[i4];
            if (i2 != this.f7150c) {
                throw new ConcurrentModificationException();
            }
            if (iArr2.length != 0) {
                AbstractC2606oe.m8094l(iArr.length, 6, iArr, iArr2);
                AbstractC2606oe.m8092k(0, objArr.length, 6, objArr, this.f7149b);
            }
        }
        if (i3 < i2) {
            int[] iArr3 = this.f7148a;
            int i5 = i3 + 1;
            AbstractC2606oe.m8086h(i5, i3, i2, iArr3, iArr3);
            Object[] objArr2 = this.f7149b;
            AbstractC2606oe.m8088i(i5, i3, i2, objArr2, objArr2);
        }
        int i6 = this.f7150c;
        if (i2 == i6) {
            int[] iArr4 = this.f7148a;
            if (i3 < iArr4.length) {
                iArr4[i3] = i;
                this.f7149b[i3] = obj;
                this.f7150c = i6 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        collection.getClass();
        int size = collection.size() + this.f7150c;
        int i = this.f7150c;
        int[] iArr = this.f7148a;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f7149b;
            int[] iArr2 = new int[size];
            this.f7148a = iArr2;
            this.f7149b = new Object[size];
            if (i > 0) {
                AbstractC2606oe.m8094l(i, 6, iArr, iArr2);
                AbstractC2606oe.m8092k(0, this.f7150c, 6, objArr, this.f7149b);
            }
        }
        if (this.f7150c != i) {
            throw new ConcurrentModificationException();
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f7150c != 0) {
            this.f7148a = im4.f7310a;
            this.f7149b = im4.f7311b;
            this.f7150c = 0;
        }
        if (this.f7150c != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? u30.m10247E(this, null, 0) : u30.m10247E(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.f7150c != ((Set) obj).size()) {
            return false;
        }
        try {
            int i = this.f7150c;
            for (int i2 = 0; i2 < i; i2++) {
                if (!((Set) obj).contains(this.f7149b[i2])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f7148a;
        int i = this.f7150c;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f7150c <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C0519ce(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iM10247E = obj == null ? u30.m10247E(this, null, 0) : u30.m10247E(this, obj, obj.hashCode());
        if (iM10247E < 0) {
            return false;
        }
        m4913a(iM10247E);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        boolean z = false;
        for (int i = this.f7150c - 1; -1 < i; i--) {
            if (!h10.m4394x0(collection, this.f7149b[i])) {
                m4913a(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f7150c;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int i = this.f7150c;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        } else if (objArr.length > i) {
            objArr[i] = null;
        }
        AbstractC2606oe.m8088i(0, 0, this.f7150c, this.f7149b, objArr);
        return objArr;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f7150c * 14);
        sb.append('{');
        int i = this.f7150c;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object obj = this.f7149b[i2];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return AbstractC2606oe.m8099o(this.f7149b, 0, this.f7150c);
    }
}
