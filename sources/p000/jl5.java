package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class jl5 extends mk5 {

    /* JADX INFO: renamed from: w */
    public static final Object[] f8548w;

    /* JADX INFO: renamed from: x */
    public static final jl5 f8549x;

    /* JADX INFO: renamed from: c */
    public final transient Object[] f8550c;

    /* JADX INFO: renamed from: d */
    public final transient int f8551d;

    /* JADX INFO: renamed from: e */
    public final transient Object[] f8552e;

    /* JADX INFO: renamed from: f */
    public final transient int f8553f;

    /* JADX INFO: renamed from: v */
    public final transient int f8554v;

    static {
        Object[] objArr = new Object[0];
        f8548w = objArr;
        f8549x = new jl5(0, 0, 0, objArr, objArr);
    }

    public jl5(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        this.f8550c = objArr;
        this.f8551d = i;
        this.f8552e = objArr2;
        this.f8553f = i2;
        this.f8554v = i3;
    }

    @Override // p000.lj5
    /* JADX INFO: renamed from: a */
    public final int mo4962a(Object[] objArr) {
        Object[] objArr2 = this.f8550c;
        int i = this.f8554v;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // p000.lj5
    /* JADX INFO: renamed from: b */
    public final int mo4963b() {
        return this.f8554v;
    }

    @Override // p000.lj5
    /* JADX INFO: renamed from: c */
    public final int mo4964c() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        Object[] objArr = this.f8552e;
        if (objArr.length == 0) {
            return false;
        }
        int iRotateLeft = (int) (((long) Integer.rotateLeft((int) (((long) obj.hashCode()) * (-862048943)), 15)) * 461845907);
        while (true) {
            int i = iRotateLeft & this.f8553f;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iRotateLeft = i + 1;
        }
    }

    @Override // p000.lj5
    /* JADX INFO: renamed from: d */
    public final Object[] mo4965d() {
        return this.f8550c;
    }

    @Override // p000.mk5, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f8551d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        zj5 il5Var = this.f10669b;
        if (il5Var == null) {
            oj5 oj5Var = zj5.f20587b;
            int i = this.f8554v;
            il5Var = i == 0 ? il5.f7297e : new il5(i, this.f8550c);
            this.f10669b = il5Var;
        }
        return il5Var.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f8554v;
    }
}
