package p000;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: fe */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1436fe implements Collection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1478ge f4965a;

    public C1436fe(C1478ge c1478ge) {
        this.f4965a = c1478ge;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f4965a.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f4965a.m10827a(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f4965a.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C0519ce(this.f4965a, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        C1478ge c1478ge = this.f4965a;
        int iM10827a = c1478ge.m10827a(obj);
        if (iM10827a < 0) {
            return false;
        }
        c1478ge.m10833g(iM10827a);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        C1478ge c1478ge = this.f4965a;
        int i = c1478ge.f18035c;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (collection.contains(c1478ge.m10835i(i2))) {
                c1478ge.m10833g(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        C1478ge c1478ge = this.f4965a;
        int i = c1478ge.f18035c;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (!collection.contains(c1478ge.m10835i(i2))) {
                c1478ge.m10833g(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f4965a.f18035c;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C1478ge c1478ge = this.f4965a;
        int i = c1478ge.f18035c;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = c1478ge.m10835i(i2);
        }
        if (objArr.length > i) {
            objArr[i] = null;
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        C1478ge c1478ge = this.f4965a;
        int i = c1478ge.f18035c;
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = c1478ge.m10835i(i2);
        }
        return objArr;
    }
}
