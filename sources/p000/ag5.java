package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ag5 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Iterator f302a;

    public ag5(Iterator it) {
        this.f302a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f302a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return new ej5((String) this.f302a.next());
    }
}
