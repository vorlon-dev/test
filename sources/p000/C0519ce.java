package p000;

import java.util.Iterator;

/* JADX INFO: renamed from: ce */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0519ce implements Iterator, h42 {

    /* JADX INFO: renamed from: a */
    public int f2189a;

    /* JADX INFO: renamed from: b */
    public int f2190b;

    /* JADX INFO: renamed from: c */
    public boolean f2191c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f2192d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f2193e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0519ce(C1478ge c1478ge, int i) {
        this(c1478ge.f18035c);
        this.f2192d = i;
        switch (i) {
            case 1:
                this.f2193e = c1478ge;
                this(c1478ge.f18035c);
                break;
            default:
                this.f2193e = c1478ge;
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2190b < this.f2189a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objM10832f;
        if (!hasNext()) {
            qg1.m9207o();
            return null;
        }
        int i = this.f2190b;
        int i2 = this.f2192d;
        Object obj = this.f2193e;
        switch (i2) {
            case 0:
                objM10832f = ((C1478ge) obj).m10832f(i);
                break;
            case 1:
                objM10832f = ((C1478ge) obj).m10835i(i);
                break;
            default:
                objM10832f = ((C1567ie) obj).f7149b[i];
                break;
        }
        this.f2190b++;
        this.f2191c = true;
        return objM10832f;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f2191c) {
            C0522cg.m1953m("Call next() before removing an element.");
            return;
        }
        int i = this.f2190b - 1;
        this.f2190b = i;
        int i2 = this.f2192d;
        Object obj = this.f2193e;
        switch (i2) {
            case 0:
                ((C1478ge) obj).m10833g(i);
                break;
            case 1:
                ((C1478ge) obj).m10833g(i);
                break;
            default:
                ((C1567ie) obj).m4913a(i);
                break;
        }
        this.f2189a--;
        this.f2191c = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0519ce(C1567ie c1567ie) {
        this(c1567ie.f7150c);
        this.f2192d = 2;
        this.f2193e = c1567ie;
    }

    public C0519ce(int i) {
        this.f2189a = i;
    }
}
