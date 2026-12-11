package p000;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ei5 extends AbstractList implements RandomAccess, ph5 {

    /* JADX INFO: renamed from: d */
    public static final Object[] f4421d;

    /* JADX INFO: renamed from: e */
    public static final ei5 f4422e;

    /* JADX INFO: renamed from: a */
    public boolean f4423a;

    /* JADX INFO: renamed from: b */
    public Object[] f4424b;

    /* JADX INFO: renamed from: c */
    public int f4425c;

    static {
        Object[] objArr = new Object[0];
        f4421d = objArr;
        f4422e = new ei5(objArr, 0, false);
    }

    public ei5(Object[] objArr, int i, boolean z) {
        this.f4423a = z;
        this.f4424b = objArr;
        this.f4425c = i;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3414a(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof RandomAccess)) {
            return super.equals(obj);
        }
        List list = (List) obj;
        int size = size();
        if (size != list.size()) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            if (!get(i).equals(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        m3416c();
        if (i < 0 || i > (i2 = this.f4425c)) {
            C0522cg.m1949i(n32.m7628d(i, this.f4425c, "Index:", ", Size:"));
            return;
        }
        Object[] objArr = this.f4424b;
        if (i2 < objArr.length) {
            System.arraycopy(objArr, i, objArr, i + 1, i2 - i);
        } else {
            Object[] objArr2 = new Object[vc4.m10661n(objArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.f4424b, 0, objArr2, 0, i);
            System.arraycopy(this.f4424b, i, objArr2, i + 1, this.f4425c - i);
            this.f4424b = objArr2;
        }
        this.f4424b[i] = obj;
        this.f4425c++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m3416c();
        return super.addAll(collection);
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ei5 m3415b(int i) {
        if (i >= this.f4425c) {
            return new ei5(i == 0 ? f4421d : Arrays.copyOf(this.f4424b, i), this.f4425c, true);
        }
        a73.m203n();
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m3416c() {
        if (this.f4423a) {
            return;
        }
        qg1.m9196d();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m3416c();
        super.clear();
    }

    /* JADX INFO: renamed from: d */
    public final void m3417d(int i) {
        if (i < 0 || i >= this.f4425c) {
            C0522cg.m1949i(n32.m7628d(i, this.f4425c, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof RandomAccess)) {
            return m3414a(obj);
        }
        List list = (List) obj;
        int i = this.f4425c;
        if (i != list.size()) {
            return false;
        }
        if (!(obj instanceof ei5)) {
            for (int i2 = 0; i2 < i; i2++) {
                if (!this.f4424b[i2].equals(list.get(i2))) {
                    return false;
                }
            }
            return true;
        }
        ei5 ei5Var = (ei5) obj;
        for (int i3 = 0; i3 < i; i3++) {
            if (!this.f4424b[i3].equals(ei5Var.f4424b[i3])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        m3417d(i);
        return this.f4424b[i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = this.f4425c;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode = (iHashCode * 31) + this.f4424b[i2].hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        m3416c();
        m3417d(i);
        Object[] objArr = this.f4424b;
        Object obj = objArr[i];
        int i2 = this.f4425c;
        if (i < i2 - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (i2 - i) - 1);
        }
        this.f4425c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        m3416c();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        m3416c();
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m3416c();
        m3417d(i);
        Object[] objArr = this.f4424b;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f4425c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        m3416c();
        return super.addAll(i, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m3416c();
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m3416c();
        int i = this.f4425c;
        Object[] objArr = this.f4424b;
        if (i == objArr.length) {
            this.f4424b = Arrays.copyOf(this.f4424b, vc4.m10661n(objArr.length, 3, 2, 1, 10));
        }
        Object[] objArr2 = this.f4424b;
        int i2 = this.f4425c;
        this.f4425c = i2 + 1;
        objArr2[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
