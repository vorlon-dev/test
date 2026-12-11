package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wo0 implements Iterator, h42 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18480a = 1;

    /* JADX INFO: renamed from: b */
    public final Iterator f18481b;

    /* JADX INFO: renamed from: c */
    public int f18482c;

    public wo0(xo0 xo0Var, byte b) {
        this.f18482c = xo0Var.f19093c;
        this.f18481b = xo0Var.f19092b.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f18480a;
        Iterator it = this.f18481b;
        switch (i) {
            case 0:
                break;
            case 1:
                return it.hasNext();
            default:
                return this.f18482c > 0 && it.hasNext();
        }
        while (this.f18482c > 0 && it.hasNext()) {
            it.next();
            this.f18482c--;
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f18480a;
        Iterator it = this.f18481b;
        switch (i) {
            case 0:
                break;
            case 1:
                int i2 = this.f18482c;
                this.f18482c = i2 + 1;
                if (i2 >= 0) {
                    return new hw1(i2, it.next());
                }
                i10.m4766s0();
                throw null;
            default:
                int i3 = this.f18482c;
                if (i3 != 0) {
                    this.f18482c = i3 - 1;
                    return it.next();
                }
                qg1.m9207o();
                return null;
        }
        while (this.f18482c > 0 && it.hasNext()) {
            it.next();
            this.f18482c--;
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f18480a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public wo0(Iterator it) {
        it.getClass();
        this.f18481b = it;
    }

    public wo0(xo0 xo0Var) {
        this.f18481b = xo0Var.f19092b.iterator();
        this.f18482c = xo0Var.f19093c;
    }
}
