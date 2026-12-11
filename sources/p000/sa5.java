package p000;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sa5 extends p85 implements RandomAccess, la5, rb5 {

    /* JADX INFO: renamed from: d */
    public static final long[] f15307d;

    /* JADX INFO: renamed from: e */
    public static final sa5 f15308e;

    /* JADX INFO: renamed from: b */
    public long[] f15309b;

    /* JADX INFO: renamed from: c */
    public int f15310c;

    static {
        long[] jArr = new long[0];
        f15307d = jArr;
        f15308e = new sa5(jArr, 0, false);
    }

    public sa5(long[] jArr, int i, boolean z) {
        super(z);
        this.f15309b = jArr;
        this.f15310c = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        long jLongValue = ((Long) obj).longValue();
        m8803a();
        if (i < 0 || i > (i2 = this.f15310c)) {
            C0522cg.m1949i(r85.m9478a(this.f15310c, i, (byte) 13, "Index:", ", Size:"));
            return;
        }
        int i3 = i + 1;
        long[] jArr = this.f15309b;
        int length = jArr.length;
        if (i2 < length) {
            System.arraycopy(jArr, i, jArr, i3, i2 - i);
        } else {
            long[] jArr2 = new long[vc4.m10661n(length, 3, 2, 1, 10)];
            System.arraycopy(this.f15309b, 0, jArr2, 0, i);
            System.arraycopy(this.f15309b, i, jArr2, i3, this.f15310c - i);
            this.f15309b = jArr2;
        }
        this.f15309b[i] = jLongValue;
        this.f15310c++;
        ((AbstractList) this).modCount++;
    }

    @Override // p000.p85, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m8803a();
        collection.getClass();
        if (!(collection instanceof sa5)) {
            return super.addAll(collection);
        }
        sa5 sa5Var = (sa5) collection;
        int i = sa5Var.f15310c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f15310c;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        long[] jArr = this.f15309b;
        if (i3 > jArr.length) {
            this.f15309b = Arrays.copyOf(jArr, i3);
        }
        System.arraycopy(sa5Var.f15309b, 0, this.f15309b, this.f15310c, sa5Var.f15310c);
        this.f15310c = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final long m9784b(int i) {
        m9787e(i);
        return this.f15309b[i];
    }

    @Override // p000.ma5
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final sa5 zzg(int i) {
        if (i >= this.f15310c) {
            return new sa5(i == 0 ? f15307d : Arrays.copyOf(this.f15309b, i), this.f15310c, true);
        }
        a73.m203n();
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m9786d(long j) {
        m8803a();
        int i = this.f15310c;
        int length = this.f15309b.length;
        if (i == length) {
            long[] jArr = new long[vc4.m10661n(length, 3, 2, 1, 10)];
            System.arraycopy(this.f15309b, 0, jArr, 0, this.f15310c);
            this.f15309b = jArr;
        }
        long[] jArr2 = this.f15309b;
        int i2 = this.f15310c;
        this.f15310c = i2 + 1;
        jArr2[i2] = j;
    }

    /* JADX INFO: renamed from: e */
    public final void m9787e(int i) {
        if (i < 0 || i >= this.f15310c) {
            C0522cg.m1949i(r85.m9478a(this.f15310c, i, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // p000.p85, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sa5)) {
            return super.equals(obj);
        }
        sa5 sa5Var = (sa5) obj;
        if (this.f15310c != sa5Var.f15310c) {
            return false;
        }
        long[] jArr = sa5Var.f15309b;
        for (int i = 0; i < this.f15310c; i++) {
            if (this.f15309b[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m9787e(i);
        return Long.valueOf(this.f15309b[i]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f15310c; i2++) {
            long j = this.f15309b[i2];
            byte[] bArr = ka5.f9056a;
            i = (i * 31) + ((int) (j ^ (j >>> 32)));
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i = this.f15310c;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f15309b[i2] == jLongValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // p000.p85, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        m8803a();
        m9787e(i);
        long[] jArr = this.f15309b;
        long j = jArr[i];
        int i2 = this.f15310c;
        if (i < i2 - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (i2 - i) - 1);
        }
        this.f15310c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m8803a();
        if (i2 < i) {
            C0522cg.m1949i("toIndex < fromIndex");
            return;
        }
        long[] jArr = this.f15309b;
        System.arraycopy(jArr, i2, jArr, i, this.f15310c - i2);
        this.f15310c -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        m8803a();
        m9787e(i);
        long[] jArr = this.f15309b;
        long j = jArr[i];
        jArr[i] = jLongValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f15310c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m9786d(((Long) obj).longValue());
        return true;
    }
}
