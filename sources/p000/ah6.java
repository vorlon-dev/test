package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ah6 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final if6 f326a;

    /* JADX INFO: renamed from: b */
    public int f327b;

    /* JADX INFO: renamed from: c */
    public int f328c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ch6 f329d;

    public /* synthetic */ ah6(ch6 ch6Var, if6 if6Var, int i) {
        this.f329d = ch6Var;
        this.f326a = if6Var;
        int i2 = i & 31;
        this.f327b = i2;
        this.f328c = i >>> (i2 + 5);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f327b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f327b;
        ch6 ch6Var = this.f329d;
        g36 g36Var = ch6Var.f2261b;
        int iMo4043v = g36Var.mo4043v();
        Object objCast = this.f326a.f7179b.cast(i >= iMo4043v ? ch6Var.f2262c.mo4041D(i - iMo4043v) : g36Var.mo4041D(i));
        int i2 = this.f328c;
        if (i2 == 0) {
            this.f327b = -1;
            return objCast;
        }
        int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i2) + 1;
        this.f328c >>>= iNumberOfTrailingZeros;
        this.f327b += iNumberOfTrailingZeros;
        return objCast;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
