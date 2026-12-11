package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class se2 implements Iterator, h42 {

    /* JADX INFO: renamed from: a */
    public final long f15396a;

    /* JADX INFO: renamed from: b */
    public final long f15397b;

    /* JADX INFO: renamed from: c */
    public boolean f15398c;

    /* JADX INFO: renamed from: d */
    public long f15399d;

    public se2(long j, long j2, long j3) {
        this.f15396a = j3;
        this.f15397b = j2;
        boolean z = false;
        if (j3 <= 0 ? j >= j2 : j <= j2) {
            z = true;
        }
        this.f15398c = z;
        this.f15399d = z ? j : j2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f15398c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        long j = this.f15399d;
        if (j != this.f15397b) {
            this.f15399d = this.f15396a + j;
        } else {
            if (!this.f15398c) {
                qg1.m9207o();
                return null;
            }
            this.f15398c = false;
        }
        return Long.valueOf(j);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
