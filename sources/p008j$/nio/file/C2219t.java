package p008j$.nio.file;

import java.util.Iterator;
import p008j$.desugar.sun.nio.p009fs.AbstractC2148g;

/* JADX INFO: renamed from: j$.nio.file.t */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2219t implements Iterator {

    /* JADX INFO: renamed from: a */
    public final Iterator f7790a;

    public C2219t(Iterator it) {
        this.f7790a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7790a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return AbstractC2148g.m5833d(this.f7790a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f7790a.remove();
    }
}
