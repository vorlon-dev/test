package p000;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ca5 extends p85 implements RandomAccess, ha5, rb5 {

    /* JADX INFO: renamed from: d */
    public static final int[] f2145d;

    /* JADX INFO: renamed from: e */
    public static final ca5 f2146e;

    /* JADX INFO: renamed from: b */
    public int[] f2147b;

    /* JADX INFO: renamed from: c */
    public int f2148c;

    static {
        int[] iArr = new int[0];
        f2145d = iArr;
        f2146e = new ca5(iArr, 0, false);
    }

    public ca5(int[] iArr, int i, boolean z) {
        super(z);
        this.f2147b = iArr;
        this.f2148c = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        int iIntValue = ((Integer) obj).intValue();
        m8803a();
        if (i < 0 || i > (i2 = this.f2148c)) {
            C0522cg.m1949i(r85.m9478a(this.f2148c, i, (byte) 13, "Index:", ", Size:"));
            return;
        }
        int i3 = i + 1;
        int[] iArr = this.f2147b;
        int length = iArr.length;
        if (i2 < length) {
            System.arraycopy(iArr, i, iArr, i3, i2 - i);
        } else {
            int[] iArr2 = new int[vc4.m10661n(length, 3, 2, 1, 10)];
            System.arraycopy(this.f2147b, 0, iArr2, 0, i);
            System.arraycopy(this.f2147b, i, iArr2, i3, this.f2148c - i);
            this.f2147b = iArr2;
        }
        this.f2147b[i] = iIntValue;
        this.f2148c++;
        ((AbstractList) this).modCount++;
    }

    @Override // p000.p85, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m8803a();
        collection.getClass();
        if (!(collection instanceof ca5)) {
            return super.addAll(collection);
        }
        ca5 ca5Var = (ca5) collection;
        int i = ca5Var.f2148c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f2148c;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        int[] iArr = this.f2147b;
        if (i3 > iArr.length) {
            this.f2147b = Arrays.copyOf(iArr, i3);
        }
        System.arraycopy(ca5Var.f2147b, 0, this.f2147b, this.f2148c, ca5Var.f2148c);
        this.f2148c = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // p000.ma5
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ca5 zzg(int i) {
        if (i >= this.f2148c) {
            return new ca5(i == 0 ? f2145d : Arrays.copyOf(this.f2147b, i), this.f2148c, true);
        }
        a73.m203n();
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final int m1894c(int i) {
        m1895d(i);
        return this.f2147b[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m1895d(int i) {
        if (i < 0 || i >= this.f2148c) {
            C0522cg.m1949i(r85.m9478a(this.f2148c, i, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // p000.p85, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ca5)) {
            return super.equals(obj);
        }
        ca5 ca5Var = (ca5) obj;
        if (this.f2148c != ca5Var.f2148c) {
            return false;
        }
        int[] iArr = ca5Var.f2147b;
        for (int i = 0; i < this.f2148c; i++) {
            if (this.f2147b[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m1895d(i);
        return Integer.valueOf(this.f2147b[i]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f2148c; i2++) {
            i = (i * 31) + this.f2147b[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i = this.f2148c;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f2147b[i2] == iIntValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // p000.p85, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        m8803a();
        m1895d(i);
        int[] iArr = this.f2147b;
        int i2 = iArr[i];
        int i3 = this.f2148c;
        if (i < i3 - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (i3 - i) - 1);
        }
        this.f2148c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m8803a();
        if (i2 < i) {
            C0522cg.m1949i("toIndex < fromIndex");
            return;
        }
        int[] iArr = this.f2147b;
        System.arraycopy(iArr, i2, iArr, i, this.f2148c - i2);
        this.f2148c -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        m8803a();
        m1895d(i);
        int[] iArr = this.f2147b;
        int i2 = iArr[i];
        iArr[i] = iIntValue;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2148c;
    }

    public final void zzh(int i) {
        m8803a();
        int i2 = this.f2148c;
        int length = this.f2147b.length;
        if (i2 == length) {
            int[] iArr = new int[vc4.m10661n(length, 3, 2, 1, 10)];
            System.arraycopy(this.f2147b, 0, iArr, 0, this.f2148c);
            this.f2147b = iArr;
        }
        int[] iArr2 = this.f2147b;
        int i3 = this.f2148c;
        this.f2148c = i3 + 1;
        iArr2[i3] = i;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        zzh(((Integer) obj).intValue());
        return true;
    }
}
