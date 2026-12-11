package p000;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: renamed from: vf */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2916vf implements Iterator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17637a;

    /* JADX INFO: renamed from: b */
    public int f17638b;

    /* JADX INFO: renamed from: c */
    public int f17639c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Iterable f17640d;

    public C2916vf(v85 v85Var) {
        this.f17637a = 2;
        this.f17640d = v85Var;
        this.f17638b = 0;
        this.f17639c = v85Var.mo9762b();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f17637a) {
            case 0:
                C2998xf c2998xf = (C2998xf) this.f17640d;
                if (c2998xf.f18924a != this.f17638b) {
                    throw new ConcurrentModificationException("Use Iterator#remove() instead to remove attributes while iterating.");
                }
                while (true) {
                    int i = this.f17639c;
                    if (i < c2998xf.f18924a && C2998xf.m11275l(c2998xf.f18925b[i])) {
                        this.f17639c++;
                    }
                }
                return this.f17639c < c2998xf.f18924a;
            case 1:
                return this.f17638b < this.f17639c;
            case 2:
                return this.f17638b < this.f17639c;
            default:
                return this.f17638b < this.f17639c;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f17637a;
        Iterable iterable = this.f17640d;
        switch (i) {
            case 0:
                C2998xf c2998xf = (C2998xf) iterable;
                int i2 = c2998xf.f18924a;
                if (i2 != this.f17638b) {
                    throw new ConcurrentModificationException("Use Iterator#remove() instead to remove attributes while iterating.");
                }
                int i3 = this.f17639c;
                if (i3 >= i2) {
                    qg1.m9207o();
                    return null;
                }
                C2871uf c2871uf = new C2871uf(c2998xf.f18925b[i3], (String) c2998xf.f18926c[this.f17639c], c2998xf);
                this.f17639c++;
                return c2871uf;
            case 1:
                int i4 = this.f17638b;
                if (i4 < this.f17639c) {
                    this.f17638b = i4 + 1;
                    return Byte.valueOf(((C1454fu) iterable).mo1649f(i4));
                }
                qg1.m9207o();
                return null;
            case 2:
                int i5 = this.f17638b;
                if (i5 < this.f17639c) {
                    this.f17638b = i5 + 1;
                    return Byte.valueOf(((v85) iterable).mo9761a(i5));
                }
                qg1.m9207o();
                return null;
            default:
                int i6 = this.f17638b;
                if (i6 < this.f17639c) {
                    this.f17638b = i6 + 1;
                    return Byte.valueOf(((xg5) iterable).mo371a(i6));
                }
                qg1.m9207o();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f17637a) {
            case 0:
                C2998xf c2998xf = (C2998xf) this.f17640d;
                int i = this.f17639c - 1;
                this.f17639c = i;
                c2998xf.m11286n(i);
                this.f17638b--;
                return;
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public C2916vf(xg5 xg5Var) {
        this.f17637a = 3;
        this.f17640d = xg5Var;
        this.f17638b = 0;
        this.f17639c = xg5Var.mo372b();
    }

    public C2916vf(C1454fu c1454fu) {
        this.f17637a = 1;
        this.f17640d = c1454fu;
        this.f17638b = 0;
        this.f17639c = c1454fu.size();
    }

    public C2916vf(C2998xf c2998xf) {
        this.f17637a = 0;
        this.f17640d = c2998xf;
        this.f17638b = c2998xf.f18924a;
        this.f17639c = 0;
    }
}
