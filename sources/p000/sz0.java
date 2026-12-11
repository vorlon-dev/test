package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class sz0 implements Iterator, h42 {

    /* JADX INFO: renamed from: a */
    public final Iterator f15767a;

    /* JADX INFO: renamed from: b */
    public int f15768b = -1;

    /* JADX INFO: renamed from: c */
    public Object f15769c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ tz0 f15770d;

    public sz0(tz0 tz0Var) {
        this.f15770d = tz0Var;
        this.f15767a = ((qw3) tz0Var.f16630b).iterator();
    }

    /* JADX INFO: renamed from: a */
    public final void m9922a() {
        Object next;
        do {
            Iterator it = this.f15767a;
            if (!it.hasNext()) {
                this.f15768b = 0;
                return;
            }
            next = it.next();
        } while (!((Boolean) this.f15770d.f16631c.invoke(next)).booleanValue());
        this.f15769c = next;
        this.f15768b = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f15768b == -1) {
            m9922a();
        }
        return this.f15768b == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f15768b == -1) {
            m9922a();
        }
        if (this.f15768b == 0) {
            qg1.m9207o();
            return null;
        }
        Object obj = this.f15769c;
        this.f15769c = null;
        this.f15768b = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
