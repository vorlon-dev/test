package p000;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ub5 extends p85 implements RandomAccess {

    /* JADX INFO: renamed from: d */
    public static final Object[] f16877d;

    /* JADX INFO: renamed from: e */
    public static final ub5 f16878e;

    /* JADX INFO: renamed from: b */
    public Object[] f16879b;

    /* JADX INFO: renamed from: c */
    public int f16880c;

    static {
        Object[] objArr = new Object[0];
        f16877d = objArr;
        f16878e = new ub5(objArr, 0, false);
    }

    public ub5(Object[] objArr, int i, boolean z) {
        super(z);
        this.f16879b = objArr;
        this.f16880c = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        m8803a();
        if (i < 0 || i > (i2 = this.f16880c)) {
            C0522cg.m1949i(r85.m9478a(this.f16880c, i, (byte) 13, "Index:", ", Size:"));
            return;
        }
        int i3 = i + 1;
        Object[] objArr = this.f16879b;
        int length = objArr.length;
        if (i2 < length) {
            System.arraycopy(objArr, i, objArr, i3, i2 - i);
        } else {
            Object[] objArr2 = new Object[vc4.m10661n(length, 3, 2, 1, 10)];
            System.arraycopy(this.f16879b, 0, objArr2, 0, i);
            System.arraycopy(this.f16879b, i, objArr2, i3, this.f16880c - i);
            this.f16879b = objArr2;
        }
        this.f16879b[i] = obj;
        this.f16880c++;
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: b */
    public final void m10358b(int i) {
        if (i < 0 || i >= this.f16880c) {
            C0522cg.m1949i(r85.m9478a(this.f16880c, i, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // p000.p85, java.util.AbstractList, java.util.Collection, java.util.List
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
        int i = this.f16880c;
        if (i != list.size()) {
            return false;
        }
        if (!(obj instanceof ub5)) {
            for (int i2 = 0; i2 < i; i2++) {
                if (!this.f16879b[i2].equals(list.get(i2))) {
                    return false;
                }
            }
            return true;
        }
        ub5 ub5Var = (ub5) obj;
        for (int i3 = 0; i3 < i; i3++) {
            if (!this.f16879b[i3].equals(ub5Var.f16879b[i3])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        m10358b(i);
        return this.f16879b[i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = this.f16880c;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode = (iHashCode * 31) + this.f16879b[i2].hashCode();
        }
        return iHashCode;
    }

    @Override // p000.p85, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        m8803a();
        m10358b(i);
        Object[] objArr = this.f16879b;
        Object obj = objArr[i];
        int i2 = this.f16880c;
        if (i < i2 - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (i2 - i) - 1);
        }
        this.f16880c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        m8803a();
        m10358b(i);
        Object[] objArr = this.f16879b;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f16880c;
    }

    @Override // p000.ma5
    public final /* bridge */ /* synthetic */ ma5 zzg(int i) {
        if (i >= this.f16880c) {
            return new ub5(i == 0 ? f16877d : Arrays.copyOf(this.f16879b, i), this.f16880c, true);
        }
        a73.m203n();
        return null;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m8803a();
        int i = this.f16880c;
        int length = this.f16879b.length;
        if (i == length) {
            this.f16879b = Arrays.copyOf(this.f16879b, vc4.m10661n(length, 3, 2, 1, 10));
        }
        Object[] objArr = this.f16879b;
        int i2 = this.f16880c;
        this.f16880c = i2 + 1;
        objArr[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
