package p000;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class c44 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2044a;

    /* JADX INFO: renamed from: b */
    public int f2045b;

    /* JADX INFO: renamed from: c */
    public boolean f2046c;

    /* JADX INFO: renamed from: d */
    public Iterator f2047d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractMap f2048e;

    public /* synthetic */ c44(ac5 ac5Var) {
        this.f2044a = 1;
        Objects.requireNonNull(ac5Var);
        this.f2048e = ac5Var;
        this.f2045b = -1;
    }

    /* JADX INFO: renamed from: a */
    public Iterator m1832a() {
        if (this.f2047d == null) {
            this.f2047d = ((a44) this.f2048e).f78b.entrySet().iterator();
        }
        return this.f2047d;
    }

    /* JADX INFO: renamed from: b */
    public Iterator m1833b() {
        if (this.f2047d == null) {
            this.f2047d = ((ac5) this.f2048e).f198c.entrySet().iterator();
        }
        return this.f2047d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f2044a;
        AbstractMap abstractMap = this.f2048e;
        switch (i) {
            case 0:
                a44 a44Var = (a44) abstractMap;
                if (this.f2045b + 1 >= a44Var.f77a.size()) {
                    return !a44Var.f78b.isEmpty() && m1832a().hasNext();
                }
                return true;
            default:
                ac5 ac5Var = (ac5) abstractMap;
                if (this.f2045b + 1 >= ac5Var.f197b) {
                    return !ac5Var.f198c.isEmpty() && m1833b().hasNext();
                }
                return true;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f2044a;
        AbstractMap abstractMap = this.f2048e;
        switch (i) {
            case 0:
                this.f2046c = true;
                int i2 = this.f2045b + 1;
                this.f2045b = i2;
                a44 a44Var = (a44) abstractMap;
                return i2 < a44Var.f77a.size() ? (Map.Entry) a44Var.f77a.get(this.f2045b) : (Map.Entry) m1832a().next();
            default:
                this.f2046c = true;
                int i3 = this.f2045b + 1;
                this.f2045b = i3;
                ac5 ac5Var = (ac5) abstractMap;
                return i3 < ac5Var.f197b ? (bc5) ac5Var.f196a[i3] : (Map.Entry) m1833b().next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i = this.f2044a;
        AbstractMap abstractMap = this.f2048e;
        switch (i) {
            case 0:
                a44 a44Var = (a44) abstractMap;
                if (!this.f2046c) {
                    C0522cg.m1953m("remove() was called before next()");
                } else {
                    this.f2046c = false;
                    int i2 = a44.f76f;
                    a44Var.m163b();
                    if (this.f2045b >= a44Var.f77a.size()) {
                        m1832a().remove();
                    } else {
                        int i3 = this.f2045b;
                        this.f2045b = i3 - 1;
                        a44Var.m168h(i3);
                    }
                }
                break;
            default:
                if (!this.f2046c) {
                    C0522cg.m1953m("remove() was called before next()");
                } else {
                    this.f2046c = false;
                    ac5 ac5Var = (ac5) abstractMap;
                    ac5Var.m322f();
                    int i4 = this.f2045b;
                    if (i4 >= ac5Var.f197b) {
                        m1833b().remove();
                    } else {
                        this.f2045b = i4 - 1;
                        ac5Var.m320d(i4);
                    }
                }
                break;
        }
    }

    public c44(a44 a44Var) {
        this.f2044a = 0;
        this.f2048e = a44Var;
        this.f2045b = -1;
    }
}
