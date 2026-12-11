package p000;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sr1 extends mo4 {

    /* JADX INFO: renamed from: b */
    public int f15656b;

    /* JADX INFO: renamed from: c */
    public Object f15657c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Iterator f15658d;

    public sr1(mo4 mo4Var) {
        super(0);
        this.f15658d = mo4Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f15656b > 0 || this.f15658d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f15656b <= 0) {
            k13 k13Var = (k13) this.f15658d.next();
            this.f15657c = k13Var.f8848a;
            this.f15656b = k13Var.m6652a();
        }
        this.f15656b--;
        Object obj = this.f15657c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
