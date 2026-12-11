package p000;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;

/* JADX INFO: renamed from: je */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2362je implements Iterator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8366a;

    /* JADX INFO: renamed from: b */
    public int f8367b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Iterable f8368c;

    public C2362je(ik3 ik3Var) {
        this.f8366a = 1;
        this.f8368c = ik3Var;
        this.f8367b = ik3Var.f7278b - 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f8366a;
        Iterable iterable = this.f8368c;
        switch (i) {
            case 0:
                return this.f8367b < ((C2411ke) iterable).f9131a.length;
            case 1:
                return this.f8367b >= 0;
            case 2:
                n75 n75Var = (n75) iterable;
                return this.f8367b < n75Var.m7680b() - n75Var.m7679a();
            default:
                return this.f8367b < ((ch6) ((C0474be) iterable).f1465b).f2264e;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f8366a;
        Iterable iterable = this.f8368c;
        switch (i) {
            case 0:
                C2411ke c2411ke = (C2411ke) iterable;
                Object[] objArr = c2411ke.f9131a;
                int i2 = this.f8367b;
                Object obj = objArr[i2];
                Object obj2 = c2411ke.f9132b[i2];
                this.f8367b = i2 + 1;
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            case 1:
                int i3 = this.f8367b;
                sn5 sn5Var = new sn5(24);
                Math.pow(2.0d, i3);
                this.f8367b--;
                return sn5Var;
            case 2:
                int i4 = this.f8367b;
                n75 n75Var = (n75) iterable;
                if (i4 >= n75Var.m7680b() - n75Var.m7679a()) {
                    qg1.m9207o();
                    return null;
                }
                Object obj3 = n75Var.f11015b.f13207a[n75Var.m7679a() + i4];
                this.f8367b = i4 + 1;
                return obj3;
            default:
                int i5 = this.f8367b;
                this.f8367b = i5 + 1;
                ch6 ch6Var = (ch6) ((C0474be) iterable).f1465b;
                return ch6Var.m1973d(ch6Var.f2263d[i5] & 31);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f8366a) {
            case 0:
                throw new UnsupportedOperationException("Can't remove elements from ImmutableSortedMap");
            case 1:
                return;
            case 2:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public C2362je(C2411ke c2411ke, int i) {
        this.f8366a = 0;
        this.f8368c = c2411ke;
        this.f8367b = i;
    }

    public /* synthetic */ C2362je(AbstractSet abstractSet, int i) {
        this.f8366a = i;
        this.f8368c = abstractSet;
        this.f8367b = 0;
    }

    /* JADX INFO: renamed from: a */
    private final void m6462a() {
    }
}
