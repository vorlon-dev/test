package p000;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Spliterator;
import java.util.Spliterators;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m85 extends AbstractCollection implements Serializable {

    /* JADX INFO: renamed from: b */
    public static final Object[] f10416b = new Object[0];

    /* JADX INFO: renamed from: c */
    public static final Object[] f10417c = new Object[0];

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10418a;

    /* JADX INFO: renamed from: a */
    public int mo3122a() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f10418a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.f10418a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo3123b(Object[] objArr);

    /* JADX INFO: renamed from: c */
    public int mo3124c() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f10418a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: d */
    public Object[] mo3595d() {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public int mo3596e() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: f */
    public int mo3597f() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: g */
    public Object[] mo3125g() {
        return null;
    }

    /* JADX INFO: renamed from: h */
    public abstract int mo4496h(Object[] objArr);

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.f10418a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.f10418a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.f10418a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Spliterator spliterator() {
        switch (this.f10418a) {
            case 0:
                break;
        }
        return Spliterators.spliterator(this, 1296);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.f10418a) {
            case 0:
                objArr.getClass();
                int size = size();
                int length = objArr.length;
                if (length < size) {
                    Object[] objArrMo3595d = mo3595d();
                    if (objArrMo3595d != null) {
                        return Arrays.copyOfRange(objArrMo3595d, mo3596e(), mo3597f(), objArr.getClass());
                    }
                    if (length != 0) {
                        objArr = Arrays.copyOf(objArr, 0);
                    }
                    objArr = Arrays.copyOf(objArr, size);
                } else if (length > size) {
                    objArr[size] = null;
                }
                mo4496h(objArr);
                return objArr;
            default:
                objArr.getClass();
                int size2 = size();
                if (objArr.length < size2) {
                    Object[] objArrMo3125g = mo3125g();
                    if (objArrMo3125g != null) {
                        return Arrays.copyOfRange(objArrMo3125g, mo3124c(), mo3122a(), objArr.getClass());
                    }
                    if (objArr.length != 0) {
                        objArr = Arrays.copyOf(objArr, 0);
                    }
                    objArr = Arrays.copyOf(objArr, size2);
                } else if (objArr.length > size2) {
                    objArr[size2] = null;
                }
                mo3123b(objArr);
                return objArr;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        switch (this.f10418a) {
            case 0:
                return toArray(f10416b);
            default:
                return toArray(f10417c);
        }
    }
}
