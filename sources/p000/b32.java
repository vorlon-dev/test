package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class b32 implements Iterator, h42 {

    /* JADX INFO: renamed from: a */
    public final f22 f1280a;

    /* JADX INFO: renamed from: b */
    public final il3 f1281b;

    /* JADX INFO: renamed from: c */
    public final r42 f1282c;

    public b32(f22 f22Var, il3 il3Var, r42 r42Var) {
        f22Var.getClass();
        this.f1280a = f22Var;
        this.f1281b = il3Var;
        this.f1282c = r42Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1281b.m11445v() != 10;
    }

    @Override // java.util.Iterator
    public final Object next() {
        r42 r42Var = this.f1282c;
        return new x64(this.f1280a, ey4.OBJ, this.f1281b, r42Var.getDescriptor(), null).mo3031s(r42Var);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
