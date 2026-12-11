package p000;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wz1 extends AbstractList implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: a */
    public final int[] f18617a;

    /* JADX INFO: renamed from: b */
    public final int f18618b;

    /* JADX INFO: renamed from: c */
    public final int f18619c;

    public wz1(int i, int i2, int[] iArr) {
        this.f18617a = iArr;
        this.f18618b = i;
        this.f18619c = i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj instanceof Integer) {
            return oq4.m8611u(this.f18617a, ((Integer) obj).intValue(), this.f18618b, this.f18619c) != -1;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wz1)) {
            return super.equals(obj);
        }
        wz1 wz1Var = (wz1) obj;
        int size = size();
        if (wz1Var.size() != size) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            if (this.f18617a[this.f18618b + i] != wz1Var.f18617a[wz1Var.f18618b + i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        jd1.m6446r(i, size());
        return Integer.valueOf(this.f18617a[this.f18618b + i]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = this.f18618b; i2 < this.f18619c; i2++) {
            i = (i * 31) + this.f18617a[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i = this.f18619c;
        int[] iArr = this.f18617a;
        int i2 = this.f18618b;
        int iM8611u = oq4.m8611u(iArr, iIntValue, i2, i);
        if (iM8611u >= 0) {
            return iM8611u - i2;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int i;
        if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            int i2 = this.f18619c;
            do {
                i2--;
                i = this.f18618b;
                if (i2 < i) {
                    i2 = -1;
                    break;
                }
            } while (this.f18617a[i2] != iIntValue);
            if (i2 >= 0) {
                return i2 - i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        Integer num = (Integer) obj;
        jd1.m6446r(i, size());
        int i2 = this.f18618b + i;
        int[] iArr = this.f18617a;
        int i3 = iArr[i2];
        num.getClass();
        iArr[i2] = num.intValue();
        return Integer.valueOf(i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18619c - this.f18618b;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        jd1.m6451w(i, i2, size());
        if (i == i2) {
            return Collections.EMPTY_LIST;
        }
        int i3 = this.f18618b;
        return new wz1(i + i3, i3 + i2, this.f18617a);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb = new StringBuilder(size() * 5);
        sb.append('[');
        int[] iArr = this.f18617a;
        int i = this.f18618b;
        sb.append(iArr[i]);
        while (true) {
            i++;
            if (i >= this.f18619c) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(iArr[i]);
        }
    }
}
