package p000;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class x72 implements ListIterator, h42 {

    /* JADX INFO: renamed from: b */
    public int f18777b;

    /* JADX INFO: renamed from: d */
    public int f18779d;

    /* JADX INFO: renamed from: e */
    public final AbstractC2941w1 f18780e;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18776a = 1;

    /* JADX INFO: renamed from: c */
    public int f18778c = -1;

    public x72(a82 a82Var, int i) {
        this.f18780e = a82Var;
        this.f18777b = i;
        this.f18779d = ((AbstractList) a82Var).modCount;
    }

    /* JADX INFO: renamed from: a */
    public void m11184a() {
        if (((AbstractList) ((y72) this.f18780e).f19468e).modCount != this.f18779d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i = this.f18776a;
        AbstractC2941w1 abstractC2941w1 = this.f18780e;
        switch (i) {
            case 0:
                m11184a();
                y72 y72Var = (y72) abstractC2941w1;
                int i2 = this.f18777b;
                this.f18777b = i2 + 1;
                y72Var.add(i2, obj);
                this.f18778c = -1;
                this.f18779d = ((AbstractList) y72Var).modCount;
                break;
            default:
                m11185b();
                a82 a82Var = (a82) abstractC2941w1;
                int i3 = this.f18777b;
                this.f18777b = i3 + 1;
                a82Var.add(i3, obj);
                this.f18778c = -1;
                this.f18779d = ((AbstractList) a82Var).modCount;
                break;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m11185b() {
        if (((AbstractList) ((a82) this.f18780e)).modCount != this.f18779d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        int i = this.f18776a;
        AbstractC2941w1 abstractC2941w1 = this.f18780e;
        switch (i) {
            case 0:
                return this.f18777b < ((y72) abstractC2941w1).f19466c;
            default:
                return this.f18777b < ((a82) abstractC2941w1).f148b;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f18776a) {
            case 0:
                return this.f18777b > 0;
            default:
                return this.f18777b > 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i = this.f18776a;
        AbstractC2941w1 abstractC2941w1 = this.f18780e;
        switch (i) {
            case 0:
                m11184a();
                int i2 = this.f18777b;
                y72 y72Var = (y72) abstractC2941w1;
                if (i2 >= y72Var.f19466c) {
                    qg1.m9207o();
                    return null;
                }
                this.f18777b = i2 + 1;
                this.f18778c = i2;
                return y72Var.f19464a[y72Var.f19465b + i2];
            default:
                m11185b();
                int i3 = this.f18777b;
                a82 a82Var = (a82) abstractC2941w1;
                if (i3 >= a82Var.f148b) {
                    qg1.m9207o();
                    return null;
                }
                this.f18777b = i3 + 1;
                this.f18778c = i3;
                return a82Var.f147a[i3];
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f18776a) {
            case 0:
                break;
        }
        return this.f18777b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i = this.f18776a;
        AbstractC2941w1 abstractC2941w1 = this.f18780e;
        switch (i) {
            case 0:
                m11184a();
                int i2 = this.f18777b;
                if (i2 <= 0) {
                    qg1.m9207o();
                    return null;
                }
                int i3 = i2 - 1;
                this.f18777b = i3;
                this.f18778c = i3;
                y72 y72Var = (y72) abstractC2941w1;
                return y72Var.f19464a[y72Var.f19465b + i3];
            default:
                m11185b();
                int i4 = this.f18777b;
                if (i4 <= 0) {
                    qg1.m9207o();
                    return null;
                }
                int i5 = i4 - 1;
                this.f18777b = i5;
                this.f18778c = i5;
                return ((a82) abstractC2941w1).f147a[i5];
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i;
        switch (this.f18776a) {
            case 0:
                i = this.f18777b;
                break;
            default:
                i = this.f18777b;
                break;
        }
        return i - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i = this.f18776a;
        AbstractC2941w1 abstractC2941w1 = this.f18780e;
        switch (i) {
            case 0:
                y72 y72Var = (y72) abstractC2941w1;
                m11184a();
                int i2 = this.f18778c;
                if (i2 == -1) {
                    C0522cg.m1953m("Call next() or previous() before removing element from the iterator.");
                } else {
                    y72Var.mo214b(i2);
                    this.f18777b = this.f18778c;
                    this.f18778c = -1;
                    this.f18779d = ((AbstractList) y72Var).modCount;
                }
                break;
            default:
                a82 a82Var = (a82) abstractC2941w1;
                m11185b();
                int i3 = this.f18778c;
                if (i3 == -1) {
                    C0522cg.m1953m("Call next() or previous() before removing element from the iterator.");
                } else {
                    a82Var.mo214b(i3);
                    this.f18777b = this.f18778c;
                    this.f18778c = -1;
                    this.f18779d = ((AbstractList) a82Var).modCount;
                }
                break;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        int i = this.f18776a;
        AbstractC2941w1 abstractC2941w1 = this.f18780e;
        switch (i) {
            case 0:
                m11184a();
                int i2 = this.f18778c;
                if (i2 == -1) {
                    C0522cg.m1953m("Call next() or previous() before replacing element from the iterator.");
                } else {
                    ((y72) abstractC2941w1).set(i2, obj);
                }
                break;
            default:
                m11185b();
                int i3 = this.f18778c;
                if (i3 == -1) {
                    C0522cg.m1953m("Call next() or previous() before replacing element from the iterator.");
                } else {
                    ((a82) abstractC2941w1).set(i3, obj);
                }
                break;
        }
    }

    public x72(y72 y72Var, int i) {
        this.f18780e = y72Var;
        this.f18777b = i;
        this.f18779d = ((AbstractList) y72Var).modCount;
    }
}
