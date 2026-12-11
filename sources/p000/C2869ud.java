package p000;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: ud */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2869ud extends AbstractC2941w1 {
    public static final C2830td Companion = new C2830td();

    /* JADX INFO: renamed from: d */
    public static final Object[] f16905d = new Object[0];

    /* JADX INFO: renamed from: a */
    public int f16906a;

    /* JADX INFO: renamed from: b */
    public Object[] f16907b = f16905d;

    /* JADX INFO: renamed from: c */
    public int f16908c;

    @Override // p000.AbstractC2941w1
    /* JADX INFO: renamed from: a */
    public final int mo213a() {
        return this.f16908c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int length;
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        int i2 = this.f16908c;
        c0003a1.getClass();
        C0003a1.m8c(i, i2);
        if (i == this.f16908c) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        m10374i();
        m10369d(this.f16908c + 1);
        int iM10373h = m10373h(this.f16906a + i);
        int i3 = this.f16908c;
        if (i < ((i3 + 1) >> 1)) {
            if (iM10373h == 0) {
                Object[] objArr = this.f16907b;
                objArr.getClass();
                length = objArr.length - 1;
            } else {
                length = iM10373h - 1;
            }
            int length2 = this.f16906a;
            if (length2 == 0) {
                Object[] objArr2 = this.f16907b;
                objArr2.getClass();
                length2 = objArr2.length;
            }
            int i4 = length2 - 1;
            int i5 = this.f16906a;
            Object[] objArr3 = this.f16907b;
            if (length >= i5) {
                objArr3[i4] = objArr3[i5];
                AbstractC2606oe.m8088i(i5, i5 + 1, length + 1, objArr3, objArr3);
            } else {
                AbstractC2606oe.m8088i(i5 - 1, i5, objArr3.length, objArr3, objArr3);
                Object[] objArr4 = this.f16907b;
                objArr4[objArr4.length - 1] = objArr4[0];
                AbstractC2606oe.m8088i(0, 1, length + 1, objArr4, objArr4);
            }
            this.f16907b[length] = obj;
            this.f16906a = i4;
        } else {
            int iM10373h2 = m10373h(i3 + this.f16906a);
            Object[] objArr5 = this.f16907b;
            if (iM10373h < iM10373h2) {
                AbstractC2606oe.m8088i(iM10373h + 1, iM10373h, iM10373h2, objArr5, objArr5);
            } else {
                AbstractC2606oe.m8088i(1, 0, iM10373h2, objArr5, objArr5);
                Object[] objArr6 = this.f16907b;
                objArr6[0] = objArr6[objArr6.length - 1];
                AbstractC2606oe.m8088i(iM10373h + 1, iM10373h, objArr6.length - 1, objArr6, objArr6);
            }
            this.f16907b[iM10373h] = obj;
        }
        this.f16908c++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        int i2 = this.f16908c;
        c0003a1.getClass();
        C0003a1.m8c(i, i2);
        if (collection.isEmpty()) {
            return false;
        }
        if (i == this.f16908c) {
            return addAll(collection);
        }
        m10374i();
        m10369d(collection.size() + this.f16908c);
        int iM10373h = m10373h(this.f16908c + this.f16906a);
        int iM10373h2 = m10373h(this.f16906a + i);
        int size = collection.size();
        if (i >= ((this.f16908c + 1) >> 1)) {
            int i3 = iM10373h2 + size;
            Object[] objArr = this.f16907b;
            if (iM10373h2 < iM10373h) {
                int i4 = size + iM10373h;
                if (i4 <= objArr.length) {
                    AbstractC2606oe.m8088i(i3, iM10373h2, iM10373h, objArr, objArr);
                } else if (i3 >= objArr.length) {
                    AbstractC2606oe.m8088i(i3 - objArr.length, iM10373h2, iM10373h, objArr, objArr);
                } else {
                    int length = iM10373h - (i4 - objArr.length);
                    AbstractC2606oe.m8088i(0, length, iM10373h, objArr, objArr);
                    Object[] objArr2 = this.f16907b;
                    AbstractC2606oe.m8088i(i3, iM10373h2, length, objArr2, objArr2);
                }
            } else {
                AbstractC2606oe.m8088i(size, 0, iM10373h, objArr, objArr);
                Object[] objArr3 = this.f16907b;
                if (i3 >= objArr3.length) {
                    AbstractC2606oe.m8088i(i3 - objArr3.length, iM10373h2, objArr3.length, objArr3, objArr3);
                } else {
                    AbstractC2606oe.m8088i(0, objArr3.length - size, objArr3.length, objArr3, objArr3);
                    Object[] objArr4 = this.f16907b;
                    AbstractC2606oe.m8088i(i3, iM10373h2, objArr4.length - size, objArr4, objArr4);
                }
            }
            m10368c(iM10373h2, collection);
            return true;
        }
        int i5 = this.f16906a;
        int length2 = i5 - size;
        Object[] objArr5 = this.f16907b;
        if (iM10373h2 < i5) {
            AbstractC2606oe.m8088i(length2, i5, objArr5.length, objArr5, objArr5);
            Object[] objArr6 = this.f16907b;
            if (size >= iM10373h2) {
                AbstractC2606oe.m8088i(objArr6.length - size, 0, iM10373h2, objArr6, objArr6);
            } else {
                AbstractC2606oe.m8088i(objArr6.length - size, 0, size, objArr6, objArr6);
                Object[] objArr7 = this.f16907b;
                AbstractC2606oe.m8088i(0, size, iM10373h2, objArr7, objArr7);
            }
        } else if (length2 >= 0) {
            AbstractC2606oe.m8088i(length2, i5, iM10373h2, objArr5, objArr5);
        } else {
            length2 += objArr5.length;
            int i6 = iM10373h2 - i5;
            int length3 = objArr5.length - length2;
            if (length3 >= i6) {
                AbstractC2606oe.m8088i(length2, i5, iM10373h2, objArr5, objArr5);
            } else {
                AbstractC2606oe.m8088i(length2, i5, i5 + length3, objArr5, objArr5);
                Object[] objArr8 = this.f16907b;
                AbstractC2606oe.m8088i(0, this.f16906a + length3, iM10373h2, objArr8, objArr8);
            }
        }
        this.f16906a = length2;
        m10368c(m10371f(iM10373h2 - size), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        m10374i();
        m10369d(this.f16908c + 1);
        int length = this.f16906a;
        if (length == 0) {
            Object[] objArr = this.f16907b;
            objArr.getClass();
            length = objArr.length;
        }
        int i = length - 1;
        this.f16906a = i;
        this.f16907b[i] = obj;
        this.f16908c++;
    }

    public final void addLast(Object obj) {
        m10374i();
        m10369d(mo213a() + 1);
        this.f16907b[m10373h(mo213a() + this.f16906a)] = obj;
        this.f16908c = mo213a() + 1;
    }

    @Override // p000.AbstractC2941w1
    /* JADX INFO: renamed from: b */
    public final Object mo214b(int i) {
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        int i2 = this.f16908c;
        c0003a1.getClass();
        C0003a1.m7b(i, i2);
        if (i == mo213a() - 1) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        m10374i();
        int iM10373h = m10373h(this.f16906a + i);
        Object[] objArr = this.f16907b;
        Object obj = objArr[iM10373h];
        int i3 = this.f16908c >> 1;
        int i4 = this.f16906a;
        if (i < i3) {
            if (iM10373h >= i4) {
                AbstractC2606oe.m8088i(i4 + 1, i4, iM10373h, objArr, objArr);
            } else {
                AbstractC2606oe.m8088i(1, 0, iM10373h, objArr, objArr);
                Object[] objArr2 = this.f16907b;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i5 = this.f16906a;
                AbstractC2606oe.m8088i(i5 + 1, i5, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f16907b;
            int i6 = this.f16906a;
            objArr3[i6] = null;
            this.f16906a = m10370e(i6);
        } else {
            int iM10373h2 = m10373h((mo213a() - 1) + i4);
            Object[] objArr4 = this.f16907b;
            if (iM10373h <= iM10373h2) {
                AbstractC2606oe.m8088i(iM10373h, iM10373h + 1, iM10373h2 + 1, objArr4, objArr4);
            } else {
                AbstractC2606oe.m8088i(iM10373h, iM10373h + 1, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.f16907b;
                objArr5[objArr5.length - 1] = objArr5[0];
                AbstractC2606oe.m8088i(0, 1, iM10373h2 + 1, objArr5, objArr5);
            }
            this.f16907b[iM10373h2] = null;
        }
        this.f16908c--;
        return obj;
    }

    /* JADX INFO: renamed from: c */
    public final void m10368c(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f16907b.length;
        while (i < length && it.hasNext()) {
            this.f16907b[i] = it.next();
            i++;
        }
        int i2 = this.f16906a;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.f16907b[i3] = it.next();
        }
        this.f16908c = collection.size() + this.f16908c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            m10374i();
            m10372g(this.f16906a, m10373h(mo213a() + this.f16906a));
        }
        this.f16906a = 0;
        this.f16908c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m10369d(int i) {
        if (i < 0) {
            C0522cg.m1953m("Deque is too big.");
            return;
        }
        Object[] objArr = this.f16907b;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == f16905d) {
            if (i < 10) {
                i = 10;
            }
            this.f16907b = new Object[i];
            return;
        }
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        int length = objArr.length;
        c0003a1.getClass();
        Object[] objArr2 = new Object[C0003a1.m10e(length, i)];
        Object[] objArr3 = this.f16907b;
        AbstractC2606oe.m8088i(0, this.f16906a, objArr3.length, objArr3, objArr2);
        Object[] objArr4 = this.f16907b;
        int length2 = objArr4.length;
        int i2 = this.f16906a;
        AbstractC2606oe.m8088i(length2 - i2, 0, i2, objArr4, objArr2);
        this.f16906a = 0;
        this.f16907b = objArr2;
    }

    /* JADX INFO: renamed from: e */
    public final int m10370e(int i) {
        Object[] objArr = this.f16907b;
        objArr.getClass();
        if (i == objArr.length - 1) {
            return 0;
        }
        return i + 1;
    }

    /* JADX INFO: renamed from: f */
    public final int m10371f(int i) {
        return i < 0 ? i + this.f16907b.length : i;
    }

    /* JADX INFO: renamed from: g */
    public final void m10372g(int i, int i2) {
        Object[] objArr = this.f16907b;
        if (i < i2) {
            AbstractC2606oe.m8106v(objArr, i, i2);
        } else {
            Arrays.fill(objArr, i, objArr.length, (Object) null);
            AbstractC2606oe.m8106v(this.f16907b, 0, i2);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        int i2 = this.f16908c;
        c0003a1.getClass();
        C0003a1.m7b(i, i2);
        return this.f16907b[m10373h(this.f16906a + i)];
    }

    /* JADX INFO: renamed from: h */
    public final int m10373h(int i) {
        Object[] objArr = this.f16907b;
        return i >= objArr.length ? i - objArr.length : i;
    }

    /* JADX INFO: renamed from: i */
    public final void m10374i() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int iM10373h = m10373h(mo213a() + this.f16906a);
        int length = this.f16906a;
        if (length < iM10373h) {
            while (length < iM10373h) {
                if (nz1.m7903b(obj, this.f16907b[length])) {
                    i = this.f16906a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (isEmpty() || (length = this.f16906a) < iM10373h) {
            return -1;
        }
        int length2 = this.f16907b.length;
        while (length < length2) {
            if (nz1.m7903b(obj, this.f16907b[length])) {
                i = this.f16906a;
            } else {
                length++;
            }
        }
        for (int i2 = 0; i2 < iM10373h; i2++) {
            if (nz1.m7903b(obj, this.f16907b[i2])) {
                length = i2 + this.f16907b.length;
                i = this.f16906a;
            }
        }
        return -1;
        return length - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return mo213a() == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr;
        int length;
        int i;
        int iM10373h = m10373h(this.f16908c + this.f16906a);
        int i2 = this.f16906a;
        if (i2 < iM10373h) {
            length = iM10373h - 1;
            if (i2 <= length) {
                while (!nz1.m7903b(obj, this.f16907b[length])) {
                    if (length != i2) {
                        length--;
                    }
                }
                i = this.f16906a;
                return length - i;
            }
            return -1;
        }
        if (!isEmpty() && this.f16906a >= iM10373h) {
            do {
                iM10373h--;
                objArr = this.f16907b;
                if (-1 >= iM10373h) {
                    objArr.getClass();
                    length = objArr.length - 1;
                    int i3 = this.f16906a;
                    if (i3 <= length) {
                        while (!nz1.m7903b(obj, this.f16907b[length])) {
                            if (length != i3) {
                                length--;
                            }
                        }
                        i = this.f16906a;
                    }
                }
                return length - i;
            } while (!nz1.m7903b(obj, objArr[iM10373h]));
            length = iM10373h + this.f16907b.length;
            i = this.f16906a;
            return length - i;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        mo214b(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iM10373h;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.f16907b.length != 0) {
            int iM10373h2 = m10373h(this.f16908c + this.f16906a);
            int i = this.f16906a;
            if (i < iM10373h2) {
                iM10373h = i;
                while (true) {
                    objArr = this.f16907b;
                    if (i >= iM10373h2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.f16907b[iM10373h] = obj;
                        iM10373h++;
                    }
                    i++;
                }
                AbstractC2606oe.m8106v(objArr, iM10373h, iM10373h2);
            } else {
                int length = this.f16907b.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.f16907b;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.f16907b[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                iM10373h = m10373h(i2);
                for (int i3 = 0; i3 < iM10373h2; i3++) {
                    Object[] objArr3 = this.f16907b;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.f16907b[iM10373h] = obj3;
                        iM10373h = m10370e(iM10373h);
                    }
                }
                z = z2;
            }
            if (z) {
                m10374i();
                this.f16908c = m10371f(iM10373h - this.f16906a);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m10374i();
        Object[] objArr = this.f16907b;
        int i = this.f16906a;
        Object obj = objArr[i];
        objArr[i] = null;
        this.f16906a = m10370e(i);
        this.f16908c = mo213a() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m10374i();
        int iM10373h = m10373h((size() - 1) + this.f16906a);
        Object[] objArr = this.f16907b;
        Object obj = objArr[iM10373h];
        objArr[iM10373h] = null;
        this.f16908c = mo213a() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        int i3 = this.f16908c;
        c0003a1.getClass();
        C0003a1.m9d(i, i2, i3);
        int i4 = i2 - i;
        if (i4 == 0) {
            return;
        }
        if (i4 == this.f16908c) {
            clear();
            return;
        }
        if (i4 == 1) {
            mo214b(i);
            return;
        }
        m10374i();
        int i5 = this.f16908c - i2;
        int i6 = this.f16906a;
        if (i < i5) {
            int iM10373h = m10373h((i - 1) + i6);
            int iM10373h2 = m10373h(this.f16906a + (i2 - 1));
            while (i > 0) {
                int i7 = iM10373h + 1;
                int iMin = Math.min(i, Math.min(i7, iM10373h2 + 1));
                Object[] objArr = this.f16907b;
                int i8 = iM10373h2 - iMin;
                int i9 = iM10373h - iMin;
                AbstractC2606oe.m8088i(i8 + 1, i9 + 1, i7, objArr, objArr);
                iM10373h = m10371f(i9);
                iM10373h2 = m10371f(i8);
                i -= iMin;
            }
            int iM10373h3 = m10373h(this.f16906a + i4);
            m10372g(this.f16906a, iM10373h3);
            this.f16906a = iM10373h3;
        } else {
            int iM10373h4 = m10373h(i6 + i2);
            int iM10373h5 = m10373h(this.f16906a + i);
            int i10 = this.f16908c;
            while (true) {
                i10 -= i2;
                if (i10 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f16907b;
                i2 = Math.min(i10, Math.min(objArr2.length - iM10373h4, objArr2.length - iM10373h5));
                Object[] objArr3 = this.f16907b;
                int i11 = iM10373h4 + i2;
                AbstractC2606oe.m8088i(iM10373h5, iM10373h4, i11, objArr3, objArr3);
                iM10373h4 = m10373h(i11);
                iM10373h5 = m10373h(iM10373h5 + i2);
            }
            int iM10373h6 = m10373h(this.f16908c + this.f16906a);
            m10372g(m10371f(iM10373h6 - i4), iM10373h6);
        }
        this.f16908c -= i4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iM10373h;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.f16907b.length != 0) {
            int iM10373h2 = m10373h(this.f16908c + this.f16906a);
            int i = this.f16906a;
            if (i < iM10373h2) {
                iM10373h = i;
                while (true) {
                    objArr = this.f16907b;
                    if (i >= iM10373h2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        this.f16907b[iM10373h] = obj;
                        iM10373h++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                AbstractC2606oe.m8106v(objArr, iM10373h, iM10373h2);
            } else {
                int length = this.f16907b.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.f16907b;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        this.f16907b[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iM10373h = m10373h(i2);
                for (int i3 = 0; i3 < iM10373h2; i3++) {
                    Object[] objArr3 = this.f16907b;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        this.f16907b[iM10373h] = obj3;
                        iM10373h = m10370e(iM10373h);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                m10374i();
                this.f16908c = m10371f(iM10373h - this.f16906a);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        int i2 = this.f16908c;
        c0003a1.getClass();
        C0003a1.m7b(i, i2);
        int iM10373h = m10373h(this.f16906a + i);
        Object[] objArr = this.f16907b;
        Object obj2 = objArr[iM10373h];
        objArr[iM10373h] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i = this.f16908c;
        if (length < i) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i);
            objNewInstance.getClass();
            objArr = (Object[]) objNewInstance;
        }
        int iM10373h = m10373h(this.f16908c + this.f16906a);
        int i2 = this.f16906a;
        if (i2 < iM10373h) {
            AbstractC2606oe.m8092k(i2, iM10373h, 2, this.f16907b, objArr);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f16907b;
            AbstractC2606oe.m8088i(0, this.f16906a, objArr2.length, objArr2, objArr);
            Object[] objArr3 = this.f16907b;
            AbstractC2606oe.m8088i(objArr3.length - this.f16906a, 0, iM10373h, objArr3, objArr);
        }
        int i3 = this.f16908c;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[mo213a()]);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        m10374i();
        m10369d(collection.size() + mo213a());
        m10368c(m10373h(mo213a() + this.f16906a), collection);
        return true;
    }
}
