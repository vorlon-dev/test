package p000;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class oh3 extends AbstractList implements RandomAccess, ky1 {

    /* JADX INFO: renamed from: d */
    public static final oh3 f11832d = new oh3(new Object[0], 0, false);

    /* JADX INFO: renamed from: a */
    public boolean f11833a;

    /* JADX INFO: renamed from: b */
    public Object[] f11834b;

    /* JADX INFO: renamed from: c */
    public int f11835c;

    public oh3(Object[] objArr, int i, boolean z) {
        this.f11833a = z;
        this.f11834b = objArr;
        this.f11835c = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m8136a(int i) {
        if (i < 0 || i >= this.f11835c) {
            StringBuilder sbM7639o = n32.m7639o(i, "Index:", ", Size:");
            sbM7639o.append(this.f11835c);
            throw new IndexOutOfBoundsException(sbM7639o.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        m8137b();
        if (i < 0 || i > (i2 = this.f11835c)) {
            StringBuilder sbM7639o = n32.m7639o(i, "Index:", ", Size:");
            sbM7639o.append(this.f11835c);
            throw new IndexOutOfBoundsException(sbM7639o.toString());
        }
        Object[] objArr = this.f11834b;
        if (i2 < objArr.length) {
            System.arraycopy(objArr, i, objArr, i + 1, i2 - i);
        } else {
            Object[] objArr2 = new Object[((i2 * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.f11834b, i, objArr2, i + 1, this.f11835c - i);
            this.f11834b = objArr2;
        }
        this.f11834b[i] = obj;
        this.f11835c++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m8137b();
        return super.addAll(collection);
    }

    /* JADX INFO: renamed from: b */
    public final void m8137b() {
        if (this.f11833a) {
            return;
        }
        qg1.m9196d();
    }

    /* JADX INFO: renamed from: c */
    public final oh3 m8138c(int i) {
        if (i >= this.f11835c) {
            return new oh3(Arrays.copyOf(this.f11834b, i), this.f11835c, true);
        }
        a73.m203n();
        return null;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m8137b();
        super.clear();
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
    public final Object get(int i) {
        m8136a(i);
        return this.f11834b[i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int iHashCode = 1;
        for (int i = 0; i < size; i++) {
            iHashCode = (iHashCode * 31) + get(i).hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        m8137b();
        m8136a(i);
        Object[] objArr = this.f11834b;
        Object obj = objArr[i];
        int i2 = this.f11835c;
        if (i < i2 - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (i2 - i) - 1);
        }
        this.f11835c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        m8137b();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        m8137b();
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m8137b();
        m8136a(i);
        Object[] objArr = this.f11834b;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f11835c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        m8137b();
        return super.addAll(i, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m8137b();
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m8137b();
        int i = this.f11835c;
        Object[] objArr = this.f11834b;
        if (i == objArr.length) {
            this.f11834b = Arrays.copyOf(objArr, ((i * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f11834b;
        int i2 = this.f11835c;
        this.f11835c = i2 + 1;
        objArr2[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
