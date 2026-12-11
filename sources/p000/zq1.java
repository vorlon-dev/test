package p000;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zq1 extends ar1 {

    /* JADX INFO: renamed from: a */
    public Object[] f20677a;

    /* JADX INFO: renamed from: b */
    public int f20678b;

    /* JADX INFO: renamed from: c */
    public boolean f20679c;

    public zq1(int i) {
        dc0.m2970K(i, "initialCapacity");
        this.f20677a = new Object[i];
        this.f20678b = 0;
    }

    /* JADX INFO: renamed from: c */
    public final void m12027c(Object obj) {
        obj.getClass();
        m12030f(1);
        Object[] objArr = this.f20677a;
        int i = this.f20678b;
        this.f20678b = i + 1;
        objArr[i] = obj;
    }

    /* JADX INFO: renamed from: d */
    public final void m12028d(Object... objArr) {
        int length = objArr.length;
        yk3.m11646g(length, objArr);
        m12030f(length);
        System.arraycopy(objArr, 0, this.f20677a, this.f20678b, length);
        this.f20678b += length;
    }

    /* JADX INFO: renamed from: e */
    public final void m12029e(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            m12030f(collection.size());
            if (collection instanceof br1) {
                this.f20678b = ((br1) collection).mo1579b(this.f20678b, this.f20677a);
                return;
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            mo1211a(it.next());
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m12030f(int i) {
        Object[] objArr = this.f20677a;
        int iM1210b = ar1.m1210b(objArr.length, this.f20678b + i);
        if (iM1210b > objArr.length || this.f20679c) {
            this.f20677a = Arrays.copyOf(this.f20677a, iM1210b);
            this.f20679c = false;
        }
    }
}
