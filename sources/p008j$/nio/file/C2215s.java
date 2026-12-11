package p008j$.nio.file;

import java.util.Iterator;
import java.util.function.Consumer;

/* JADX INFO: renamed from: j$.nio.file.s */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2215s implements Iterable {

    /* JADX INFO: renamed from: a */
    public final Iterable f7784a;

    public C2215s(Iterable iterable) {
        this.f7784a = iterable;
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        this.f7784a.forEach(new C2213q(consumer, 1));
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C2219t(this.f7784a.iterator());
    }
}
