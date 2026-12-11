package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vq3 implements Iterator, h42 {

    /* JADX INFO: renamed from: a */
    public int f17819a;

    /* JADX INFO: renamed from: b */
    public Object f17820b;

    /* JADX INFO: renamed from: c */
    public int f17821c;

    /* JADX INFO: renamed from: d */
    public int f17822d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ wq3 f17823e;

    public vq3(wq3 wq3Var) {
        this.f17823e = wq3Var;
        this.f17821c = wq3Var.f18510d;
        this.f17822d = wq3Var.f18509c;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m10711a() {
        this.f17819a = 3;
        int i = this.f17821c;
        if (i == 0) {
            this.f17819a = 2;
        } else {
            wq3 wq3Var = this.f17823e;
            Object[] objArr = wq3Var.f18507a;
            int i2 = this.f17822d;
            this.f17820b = objArr[i2];
            this.f17819a = 1;
            this.f17822d = (i2 + 1) % wq3Var.f18508b;
            this.f17821c = i - 1;
        }
        return this.f17819a == 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f17819a;
        if (i == 0) {
            return m10711a();
        }
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        C0522cg.m1952l("hasNext called when the iterator is in the FAILED state.");
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f17819a;
        if (i == 1) {
            this.f17819a = 0;
            return this.f17820b;
        }
        if (i == 2 || !m10711a()) {
            qg1.m9207o();
            return null;
        }
        this.f17819a = 0;
        return this.f17820b;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
