package p000;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wq3 extends AbstractC1340e1 implements RandomAccess {

    /* JADX INFO: renamed from: a */
    public final Object[] f18507a;

    /* JADX INFO: renamed from: b */
    public final int f18508b;

    /* JADX INFO: renamed from: c */
    public int f18509c;

    /* JADX INFO: renamed from: d */
    public int f18510d;

    public wq3(int i, Object[] objArr) {
        this.f18507a = objArr;
        if (i < 0) {
            C0522cg.m1951k(n32.m7629e(i, "ring buffer filled size should not be negative but it is "));
            throw null;
        }
        if (i <= objArr.length) {
            this.f18508b = objArr.length;
            this.f18510d = i;
        } else {
            C0522cg.m1947g(objArr.length, n32.m7639o(i, "ring buffer filled size: ", " cannot be larger than the buffer size: "));
            throw null;
        }
    }

    @Override // p000.AbstractC2815t
    /* JADX INFO: renamed from: a */
    public final int mo2843a() {
        return this.f18510d;
    }

    /* JADX INFO: renamed from: b */
    public final void m11055b() {
        if (20 > this.f18510d) {
            throw new IllegalArgumentException(("n shouldn't be greater than the buffer size: n = 20, size = " + this.f18510d).toString());
        }
        int i = this.f18509c;
        int i2 = this.f18508b;
        int i3 = (i + 20) % i2;
        Object[] objArr = this.f18507a;
        if (i > i3) {
            Arrays.fill(objArr, i, i2, (Object) null);
            Arrays.fill(objArr, 0, i3, (Object) null);
        } else {
            Arrays.fill(objArr, i, i3, (Object) null);
        }
        this.f18509c = i3;
        this.f18510d -= 20;
    }

    @Override // java.util.List
    public final Object get(int i) {
        C0003a1 c0003a1 = AbstractC1340e1.Companion;
        int i2 = this.f18510d;
        c0003a1.getClass();
        C0003a1.m7b(i, i2);
        return this.f18507a[(this.f18509c + i) % this.f18508b];
    }

    @Override // p000.AbstractC1340e1, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new vq3(this);
    }

    @Override // p000.AbstractC2815t, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        Object[] objArr2;
        objArr.getClass();
        int length = objArr.length;
        int i = this.f18510d;
        if (length < i) {
            objArr = Arrays.copyOf(objArr, i);
        }
        int i2 = this.f18510d;
        int i3 = this.f18509c;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            objArr2 = this.f18507a;
            if (i5 >= i2 || i3 >= this.f18508b) {
                break;
            }
            objArr[i5] = objArr2[i3];
            i5++;
            i3++;
        }
        while (i5 < i2) {
            objArr[i5] = objArr2[i4];
            i5++;
            i4++;
        }
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // p000.AbstractC2815t, java.util.Collection
    public final Object[] toArray() {
        return toArray(new Object[mo2843a()]);
    }
}
